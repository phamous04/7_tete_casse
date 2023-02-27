package char_assault;

public enum TypePlaneteTerrain {

	MARS("Mars", 3.721),
	MERCURE("Mercure", 3.7),
	TERRE("Terre", 9.807),
	LUNE("Lune", 1.62);

	TypePlaneteTerrain(String name, double gravite) {
		// TODO Auto-generated constructor stub
		this.name = name;
		this.gravite = gravite;
	}

	private final String name;
	private final double gravite;

}
