package controller;

public class DivisaoPorSubtracaoController {
	
	public DivisaoPorSubtracaoController(){
		super();
		
	}
	public int resto(int dividendo, int divisor) {
		if(divisor > dividendo) {
			return dividendo;
		}
		else {
			return resto(dividendo - divisor, divisor);
		}
	}
}
