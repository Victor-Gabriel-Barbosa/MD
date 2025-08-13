public class CoordenadaGPS {
  private final double latitude;
  private final double longitude;

  public CoordenadaGPS(double latitude, double longitude) {
    if (latitude < -90 || latitude > 90) throw new IllegalArgumentException("Latitude deve estar entre -90 e 90.");
    if (longitude < -180 || longitude > 180) throw new IllegalArgumentException("Longitude deve estar entre -180 e 180.");
    this.latitude = latitude;
    this.longitude = longitude;
  }

  public double getLatitude() {
    return latitude;
  }

  public double getLongitude() {
    return longitude;
  }
}
