package io.github.pestrowiczszymon.dynostream.vehicle;

public class VehicleNotFoundException extends RuntimeException {
    public VehicleNotFoundException(Long id) {
        super("Vehicle " + id.toString() +" not found");
    }
}
