package tosp.plugin.comun.generic.parametrizacao.model;

import tosp.foundation.core.kernel.coclass.CoClass;

public class Configuracao extends CoClass {

    public enum KDEquipamento {
        kdEquipamento1, kdEquipamento2, kdEquipamento3, kdEquipamento4, kdEquipamento5, kdEquipamento6
    }

    public enum KDCategoria {
        kdImportacao, kdExportacao, kdTransbordo, kdArmazenagem, kdOperador, kdTransito
    }
    
    public enum KDTurno {
        kdTurno1, kdTurno2, kdTurno3, kdTurno4
    }
    
    public enum KDNivelSeguranca {
        kdNivelUm, kdNivelDois, kdNivelTres
    }
    
    public enum KDPlanoMovimentacao {
        kdProposto, kdValidado, kdAprovado
    }

    public enum KDAcaoArquivo {
        KdUpload, KdDownload
    }
    
    public enum KDAcaoArquivoViagemTrem {
    	KdProcessar
    }
    
    public enum KDOpcoes {
    	kdNao, kdSim
    }
    
    public enum KDMotivoCancelManobra {
    	kdFaltamRebocadores, 
    	kdEfetivoInsuficienteAmarradores, 
    	kdOperacaoNaoEncerradaTempoManobra, // kdOnetm
    	kdOnetmDentroHorasOperacionais,
    	kdOnetmHorasOperacionaisExpiradas,
    	kdOnetmAlinhamentoOperacionalRegistrado,
    	kdLimiteManobrasParaMesmaMare,
    	kdNavioAtracadoRemarcouManobra, 
    	kdManobraCanceladaComandante, 
    	kdOutros,    	
    }
    
    public enum KDMotivoDesatracacao {
        kdMotivoDesatracacao0, // CANCELAMENTO DE MANOBRA
        kdMotivoDesatracacao1, // INDISPONIBILIDADE DE MARÉ
        kdMotivoDesatracacao2, // VACÂNCIA ANTERIOR AO CONTEINER
        kdMotivoDesatracacao3, // CONDIÇÃO DISPONÍVEL P/ PRÓXIMA MARÉ
        kdMotivoDesatracacao4, // SEM NAVIO COM PRONTIDÃO
        kdMotivoDesatracacao5, // TEMPO ENTRE SIMULTANEAS
        kdMotivoDesatracacao6, // MANUTENÇÃO
    }
     
    public enum KDBercosPA {
        kdB099A, kdB100A, kdB101A, kdB102A, kdB103A,
        kdB104A, kdB105A, kdB106A, kdB108A, kdB106B
    }
    
    public enum KDBordoPA {
    	kdBombordo(0, "BOMBORDO"),
    	kdBoreste (1, "BORESTE"), 
    	kdCentrais(2, "CENTRAIS"), 
    	kdAmbos   (3, "AMBOS");
    	
    	Integer index;
        String  name;

        KDBordoPA(Integer index, String name) {
            this.index = index;
            this.name = name;
        }
        
        @Override
        public String toString() {
        	return this.name;
        }
    }
    
    public enum KDTipoEquipamento {
        kdTipoEquipamento0(0, "GUINDASTE"),
        kdTipoEquipamento1(1, "GUINDASTE + GRAB"), 
    	kdTipoEquipamento2(2, "GUINDASTE + SPREADER"), 
    	kdTipoEquipamento3(3, "PONTE ROLANTE"),
    	kdTipoEquipamento4(4, "NÃO SE APLICA");
    	
    	Integer index;
        String  name;

        KDTipoEquipamento(Integer index, String name) {
            this.index = index;
            this.name = name;
        }
        
        @Override
        public String toString() {
        	return this.name;
        }
    }
    
    public enum KDTipoItemPA {
    	kdDescargaMecanizado  (0, "DESCARGA MECANIZADO"),
        kdDescargaConvencional(1, "DESCARGA CONVENCIONAL"),
    	kdDescargaCompanhias  (2, "DESCARGA COMPANHIAS"),
    	kdDescargaEntreposto  (3, "DESCARGA ENTREPOSTO"), 
    	kdEmbarqueMecanizado  (4, "EMBARQUE MECANIZADO"),
        kdEmbarqueConvencional(5, "EMBARQUE CONVENCIONAL"),
    	kdEmbarqueCompanhias  (6, "EMBARQUE COMPANHIAS"),
    	kdEmbarqueEntreposto  (7, "EMBARQUE ENTREPOSTO");
        
    	Integer codigo;
        String  descricao;

        KDTipoItemPA(Integer codigo, String descricao) {
            this.codigo = codigo;
            this.descricao = descricao;
        }
        
        @Override
        public String toString() {
        	return this.descricao;
        }
    }
    
    public enum KDTipoArquivoPA {
    	kdOutros                (0, "OUTROS ARQUIVOS"),
        kdCertificacaoISO       (1, "CERTIFICAÇÃO ISO14001"),
    	kdInscricaoESI          (2, "INSCRIÇÃO NO ESI (PONTOS >= 40)"),
    	kdCertificacaoAmbiental (3, "CERTIFICAÇÃO VOLUNTÁRIA AMBIENTAL"); 
		
    	KDTipoArquivoPA(Integer codigo, String descricao) {
            this.codigo = codigo;
            this.descricao = descricao;
        }
        
        Integer codigo;
        String  descricao;
        
        @Override
        public String toString() {
        	return this.descricao;
        }
    }
    
    public enum KDTipoFornecimento {
    	kdPrimeiro    (0, "PRIMEIRO"),
        kdContinuacao (1, "CONTINUAÇÃO");
    	
    	KDTipoFornecimento(Integer codigo, String descricao) {
            this.codigo = codigo;
            this.descricao = descricao;
        }
        
        Integer codigo;
        String  descricao;
        
        @Override
        public String toString() {
        	return this.descricao;
        }
    }
    
    public enum KDShipType {
    	kdShipType1  (1 ,"Container ships"),
    	kdShipType2  (2 ,"Bulk carrier ships"),
    	kdShipType3  (3 ,"Fishing vessels"),
    	kdShipType4  (4 ,"Dredgers"),
    	kdShipType5  (5 ,"High-speed craft"),
    	kdShipType6  (6 ,"Gas carriers"),
    	kdShipType7  (7 ,"Offshore ships"),
    	kdShipType8  (8 ,"Passenger ships"),
    	kdShipType9  (9 ,"Naval ships"),
    	kdShipType10 (10,"Livestock carriers"),
    	kdShipType11 (11,"Roll-on Roll-Off ships"),
    	kdShipType12 (12,"Tanker ships"),
    	kdShipType13 (13,"Heavy life ships"),
    	kdShipType14 (14,"Yacht"),
    	kdShipType15 (15,"Tugs"),
    	kdShipType16 (16,"Submarine"),
    	kdShipType17 (17,"Hovercraft"),
    	kdShipType18 (18,"Sailboat"),
    	kdShipType19 (19,"Barge"),
    	kdShipType20 (20,"Canoe");
    	
    	KDShipType(Integer codigo, String descricao) {
            this.codigo = codigo;
            this.descricao = descricao;
        }
        
        Integer codigo;
        String  descricao;
        
        @Override
        public String toString() {
        	return this.descricao;
        }
    }	
}
