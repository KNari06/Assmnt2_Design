public class OfficeFactory implements AbstractComputerFactory {
    @Override
    public Computer createComputer() {
        return new OfficeComputer();
    }

    @Override
    public Monitor createMonitor() {
        return new OfficeMonitor();
    }
}
