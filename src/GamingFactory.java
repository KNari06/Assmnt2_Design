public class GamingFactory implements AbstractComputerFactory {
    @Override
    public Computer createComputer() {
        return new GamingComputer();
    }

    @Override
    public Monitor createMonitor() {
        return new GamingMonitor();
    }
}
