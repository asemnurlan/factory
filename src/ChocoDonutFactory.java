public class ChocoDonutFactory implements DonutFactory{
    @Override
    public Donut createDonut(){
        return new ChocoDonut();
    }
}
