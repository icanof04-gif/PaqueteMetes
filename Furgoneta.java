public class Furgoneta {
		public Boolean realizar(Envio envío, String direccion){
			System.out.println("Realizando envío a " + direccion);
			return Math.random() > 0.5;
			
		}
}