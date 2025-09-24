public class Main {
    public static void main(String[] args) {
        Computer factoryGaming = ComputerFactory.createComputer("gaming");
        System.out.println(factoryGaming.getConfiguration());

        Computer factoryOffice = ComputerFactory.createComputer("office");
        System.out.println(factoryOffice.getConfiguration());

        AbstractComputerFactory gamingFactory = new GamingFactory();
        Computer abstractGamingPc = gamingFactory.createComputer();
        Monitor abstractGamingMonitor = gamingFactory.createMonitor();
        System.out.println(abstractGamingPc.getConfiguration());
        System.out.println(abstractGamingMonitor.getSpecification());

        AbstractComputerFactory officeFactory = new OfficeFactory();
        Computer abstractOfficePc = officeFactory.createComputer();
        Monitor abstractOfficeMonitor = officeFactory.createMonitor();
        System.out.println(abstractOfficePc.getConfiguration());
        System.out.println(abstractOfficeMonitor.getSpecification());
    }
}
