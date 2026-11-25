package tosp.plugin.programacaonavio.kernel.planomanobra.model;

public enum KDAcaoManobra {
	kdValidar(0){
		@Override
		public boolean isValidar(){return true;}
	}, kdAprovar(1){
		@Override
		public boolean isAprovar(){return true;}
	}, kdReprovar(2){
		@Override
		public boolean isReprovar(){return true;}
	}, kdCancelar(3){
		@Override
		public boolean isCancelar(){return true;}
	}, kdPOB(4){
		@Override
		public boolean isABordo(){return true;}
	}, kdEfetivar(5){
		@Override
		public boolean isEfetivar(){return true;}
	}, kdDesatracarFundeioDefinitivo(6){
		@Override
		public boolean isDesFundeioDefinitivo(){return true;}
	}, kdDesatracarDefinitivoFundeio(7){
		@Override
		public boolean isDesDefinitivoFundeio(){return true;}
	};
	
	private int acao;
	public boolean isValidar()              {return false;}
	public boolean isAprovar()              {return false;}
	public boolean isReprovar()             {return false;}
	public boolean isCancelar()             {return false;}
	public boolean isABordo()   	        {return false;}
	public boolean isEfetivar()          	{return false;}
	public boolean isDesFundeioDefinitivo() {return false;}
	public boolean isDesDefinitivoFundeio() {return false;}

	KDAcaoManobra(int acao) {
		this.acao = acao;
	}

	public int getAcao(){
		return this.acao;
	}

}
