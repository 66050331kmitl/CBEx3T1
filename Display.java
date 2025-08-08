public class Display implements ScoreListener {
    private String name;

    public Display(String name) {
        this.name = name;
    }

    @Override
    public void onChange(ScoreEvent event) {
        System.out.println(name +" live result: " + event.getScore());
    }
}