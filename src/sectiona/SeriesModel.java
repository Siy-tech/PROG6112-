package sectiona;

public class SeriesModel {
    public String SeriesId;
    public String SeriesName;
    public String SeriesAge;
    public String SeriesNumberOfEpisodes;

    //constructor
    public SeriesModel(String SeriesId, String SeriesName, String SeriesAge, String SeriesNumberOfEpisodes) {
        this.SeriesId = SeriesId;
        this.SeriesName = SeriesName;
        this.SeriesAge= SeriesAge;
        this.SeriesNumberOfEpisodes = SeriesNumberOfEpisodes;
    }

    public String getId() {
        return SeriesId;
    }

    @Override
    public String toString() {
        return "SERIES ID: " + SeriesId +
                "\nSERIES NAME: " + SeriesName+
                "\nSERIES AGE RESTRICTION: " + SeriesAge +
                "\nSERIES NUMBER OF EPISODES: " + SeriesNumberOfEpisodes;
    }
}

