public record Contact(String name, String phoneNumber, String email) {

    public Contact {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone number cannot be empty");
        }
    }

    @Override
    public String toString() {
        return String.format("Name: %-15s | Phone: %-15s | Email: %s", name, phoneNumber, email);
    }

    public String toFileString() {
        return name + "," + phoneNumber + "," + (email == null ? "" : email);
    }

    public static Contact fromFileString(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length >= 2) {
            String name = parts[0];
            String phone = parts[1];
            String email = parts.length > 2 ? parts[2] : "";
            try {
                return new Contact(name, phone, email);
            } catch (IllegalArgumentException e) {
                return null;
            }
        }
        return null;
    }
}
