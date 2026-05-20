import javax.swing.SwingUtilities;

public class Main
{
    public static void main(String[] args)
    {
        // SwingUtilities.invokeLater ensures that GUI creation
        // happens on the Event Dispatch Thread (EDT), not the main thread.
        // This is required for thread safety in Swing.
        SwingUtilities.invokeLater(new Runnable()
        {
            public void run()
            {
                new GameFrame();
            }
        });
    }
}