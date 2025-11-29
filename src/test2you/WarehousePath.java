package test2you;

/**
 * @author Sai Nitish Kumar Reddy Maddela
 * @version January 10, 2023
 */
public class WareHousePath {
    private String from;
    private String to;
    private int distanceCoverd;

    public WareHousePath(String from, String to, int distanceCoverd) {
        this.from = from;
        this.to = to;
        this.distanceCoverd = distanceCoverd;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public int getDistanceCoverd() {
        return distanceCoverd;
    }

    public void setDistanceCoverd(int distanceCoverd) {
        this.distanceCoverd = distanceCoverd;
    }

    @Override
    public String toString() {
        return "WareHousePath{" +
                "from='" + from + '\'' +
                ", to='" + to + '\'' +
                ", distanceCoverd=" + distanceCoverd +
                '}';
    }
}

