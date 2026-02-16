package quevedo.maximiliano.checkout.domain.entities;

public record ShippingAddress(Long id, String street, String city, String zoneId) {
    public ShippingAddress {
        if (street == null || street.isBlank()) {
            throw new IllegalArgumentException("La calle no debe ser nula o vacía");
        }
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("La ciudad no debe ser nula o vacía");
        }
        if (zoneId == null || zoneId.isBlank()) {
            throw new IllegalArgumentException("El zoneId no debe ser nulo o vacío");
        }
    }
}
