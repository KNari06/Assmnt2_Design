public class ComputerFactory {
    public static Computer createComputer(String type) {
        return switch (type.toLowerCase()) {
            case "gaming" -> new GamingComputer();
            case "office" -> new OfficeComputer();
            default -> throw new IllegalArgumentException("Unknown type: " + type);
        };
    }
}
