package fyzzbox.physicsapp.app;

import javafx.application.Platform;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/** Utilities for running JavaFX assertions on the JavaFX application thread. */
final class FxTestSupport {
    private static final AtomicBoolean TOOLKIT_STARTED = new AtomicBoolean();

    private FxTestSupport() {
    }

    static void startToolkit() throws InterruptedException {
        if (!TOOLKIT_STARTED.compareAndSet(false, true)) {
            return;
        }

        CountDownLatch started = new CountDownLatch(1);
        try {
            Platform.startup(started::countDown);
        } catch (IllegalStateException alreadyStarted) {
            started.countDown();
        }
        Platform.setImplicitExit(false);
        started.await();
    }

    static void stopToolkit() {
        Platform.exit();
    }

    static <T> T onFxThread(Callable<T> action) throws Exception {
        if (Platform.isFxApplicationThread()) {
            return action.call();
        }

        FutureTask<T> task = new FutureTask<>(action);
        Platform.runLater(task);
        try {
            return task.get();
        } catch (ExecutionException failure) {
            Throwable cause = failure.getCause();
            if (cause instanceof Exception exception) {
                throw exception;
            }
            if (cause instanceof Error error) {
                throw error;
            }
            throw new RuntimeException(cause);
        }
    }
}
