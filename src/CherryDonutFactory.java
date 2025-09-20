public class CherryDonutFactory implements DonutFactory{
    @Override
    public Donut createDonut(){
        return new CherryDonut();
    }
}
