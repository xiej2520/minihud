package fi.dy.masa.minihud.renderer.worker;

import fi.dy.masa.minihud.MiniHUD;
import fi.dy.masa.minihud.util.DataStorage;

public class ThreadWorker implements Runnable
{
    private boolean shouldRun = true;

    @Override
    public void run()
    {
        while (this.shouldRun)
        {
            try
            {
                ChunkTask task = DataStorage.INSTANCE.getNextTask();

                if (task != null)
                {
                    this.processTask(task.task);
                }
            }
            catch (InterruptedException e)
            {
                MiniHUD.logger.debug("Stopping worker thread due to an interrupt");
                return;
            }
            catch (Throwable throwable)
            {
                MiniHUD.logger.error("Exception in a worker thread task", throwable);
            }
        }
    }

    public void stopThread()
    {
        this.shouldRun = false;
    }

    protected void processTask(final Runnable task) throws InterruptedException
    {
        task.run();
    }
}
