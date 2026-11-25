/*Para encontrar os menus*/   -- 2453	menuPlugins
select * from AUT.RECURSOMENU rm
inner join AUT.RECURSO rc on rc.id = rm.id
where  rc.aplicacaoid = 5 /*ALTOM-US*/
AND rm.tipo = 2 and nvl(rm.recursomenuid,0) in (3222) ;

select * from AUT.RECURSOMENU where id in (3237, 3239, 3223) for update

call emap.pkg_menus.excluir_submenu('menuPortarias', 'menuFluxoPanCopiSaida', 3442)

select RT.*, RC.Nome from AUT.RECURSO RC INNER JOIN AUT.RECURSOTELA RT ON RT.ID = RC.ID WHERE NOME like 'telaFluxoPanCopiSaida%' ;

CALL EMAP.PKG_MENUS.CRIAR_MENU_ITEM('5', null, 'Dop', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_MENU_ITEM('5', 'menuDop', 'Cadastros', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuCadastros', 'EmpresaEmap', 'ManutenirEmpresa',
'/tosp/tosp/plugin/comun/generic/empresa/script/ManutenirEmpresaController.js',
'/tosp/tosp/plugin/comun/generic/empresa/view/ManutenirEmpresa.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuCadastros', 'TarifaPortuaria', 'ManutenirTarifaPortuaria',
'/tosp/tosp/plugin/comun/generic/tarifaportuaria/script/ManutenirTarifaPortuariaController.js',
'/tosp/tosp/plugin/comun/generic/tarifaportuaria/view/ManutenirTarifaPortuaria.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuCadastros', 'PIClub', 'ManutenirPiclub',
'/tosp/tosp/plugin/comun/generic/piclub/script/ManutenirPiclubController.js',
'/tosp/tosp/plugin/comun/generic/piclub/view/ManutenirPiclub.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuCadastros', 'Prancha', 'ManutenirPrancha',
'/tosp/tosp/plugin/programacaonavio/generic/prancha/script/ManutenirPranchaController.js',
'/tosp/tosp/plugin/programacaonavio/generic/prancha/view/ManutenirPrancha.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuCadastros', 'FluxoManutencao', 'ManutenirFluxoManutencao',
'/tosp/tosp/plugin/comun/generic/fluxo/script/ManutenirFluxoManutencaoController.js',
'/tosp/tosp/plugin/comun/generic/fluxo/view/ManutenirFluxoManutencao.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuCadastros', 'ProdutoDiversos', 'ManutenirProdutoDiversos',
'/tosp/tosp/plugin/hardware/kernel/produtodiversos/script/ManutenirProdutoDiversosController.js',
'/tosp/tosp/plugin/hardware/kernel/produtodiversos/view/ManutenirProdutoDiversos.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_MENU_ITEM('5', 'menuDop', 'EmapLineUp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuEmapLineUp', 'ManutenirEmapLineUp', 'ManutenirEmapLineUp',
'/tosp/tosp/plugin/programacaonavio/kernel/lineup/script/ManutenirEmapLineUpController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/lineup/view/ManutenirEmapLineUp.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuEmapLineUp', 'ConsultarEmapLineUp', 'ConsultarEmapLineUp',
'/tosp/tosp/plugin/programacaonavio/kernel/lineup/script/ConsultarEmapLineUpController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/lineup/view/ConsultarEmapLineUp.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuDop', 'AjusteMovimentacao', 'ManutenirAjusteMovimentacao',
'/tosp/tosp/plugin/hardware/kernel/ajustemov/script/ManutenirAjusteMovController.js',
'/tosp/tosp/plugin/hardware/kernel/ajustemov/view/ManutenirAjusteMovimentacao.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuDop', 'ConvertXmlToCsv', 'ConvertXmlToCsv',
'/tosp/tosp/plugin/programacaonavio/kernel/convertxmltocsv/script/ConvertXmlToCsvController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/convertxmltocsv/view/ManutenirConvertXmlToCsv.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_TOSP_UTILS.CRIAR_SUBMENU('5','menuDop', 'FlowMeter', 'ManutenirFlowMeter',
'/tosp/tosp/plugin/hardware/kernel/flowmeter/script/ManutenirFlowMeterController.js',
'/tosp/tosp/plugin/hardware/kernel/flowmeter/view/ManutenirFlowMeter.jsp','ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuDop', 'MigracaoJanela', 'ManutenirMigracaoJanela',
'/tosp/tosp/plugin/migracaojanela/kernel/script/ManutenirMigracaoJanelaController.js',
'/tosp/tosp/plugin/migracaojanela/kernel/view/ManutenirMigracaoJanela.jsp', 'ADMINISTRADOR');

/*BALANCAS*/
CALL EMAP.PKG_MENUS.CRIAR_MENU_ITEM('5', 'menuDop', 'Balancas', 'ADMINISTRADOR');
CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuBalancas', 'FluxoBalancaPrc', 'FluxoBalancaPrc',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoComumController.js,/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoBalancaPrcController.js',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/view/FluxoBalancaPrc.jsp', 'ADMINISTRADOR');
CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuBalancas', 'FluxoBalancaPan1', 'FluxoBalancaPan1',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoComumController.js,/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoBalancaPan1Controller.js',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/view/FluxoBalancaPan1.jsp', 'ADMINISTRADOR');
CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuBalancas', 'FluxoBalancaPan2', 'FluxoBalancaPan2',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoComumController.js,/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoBalancaPan2Controller.js',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/view/FluxoBalancaPan2.jsp', 'ADMINISTRADOR');
CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuBalancas', 'FluxoBalancaPan3', 'FluxoBalancaPan3',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoComumController.js,/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoBalancaPan3Controller.js',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/view/FluxoBalancaPan3.jsp', 'ADMINISTRADOR');

/*RELATORIOS*/
CALL EMAP.PKG_MENUS.CRIAR_MENU_ITEM('5', 'menuDop', 'RelatoriosEmap', 'ADMINISTRADOR');
CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuRelatoriosEmap', 'RelatorioGerencial', 'RelatorioGerencial',
'/tosp/tosp/plugin/hardware/kernel/relatorios/script/RelatorioGerencialController.js',
'/tosp/tosp/plugin/hardware/kernel/relatorios/view/RelatorioGerencial.jsp', 'ADMINISTRADOR');
CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuRelatoriosEmap', 'RelatorioPesagem', 'RelatorioPesagem',
'/tosp/tosp/plugin/hardware/kernel/relatorios/script/RelatorioPesagemController.js',
'/tosp/tosp/plugin/hardware/kernel/relatorios/view/RelatorioPesagem.jsp', 'ADMINISTRADOR');
CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuRelatoriosEmap', 'RelatorioContainer', 'RelatorioContainer',
'/tosp/tosp/plugin/hardware/kernel/relatorios/script/RelatorioContainerController.js',
'/tosp/tosp/plugin/hardware/kernel/relatorios/view/RelatorioContainer.jsp', 'ADMINISTRADOR');


CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuDop', 'PedidoFundeio', 'ManutenirPedidoFundeio',
'/tosp/tosp/plugin/programacaonavio/kernel/pedidofundeio/script/ManutenirPedidoFundeioController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/pedidofundeio/view/ManutenirPedidoFundeio.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_MENU_ITEM('5', null, 'Gesep', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuGesep', 'VistoriaEmap', 'VistoriaEmap',
'/tosp/tosp/plugin/comun/generic/vistoria/script/ManutenirVistoriaController.js',
'/tosp/tosp/plugin/comun/generic/vistoria/view/ManutenirVistoria.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_MENU_ITEM('5', 'menuGesep', 'Portarias', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuPortarias', 'FluxoPrcEntrada1', 'FluxoPrcEntrada',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoComumController.js,/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoPrcEntradaController.js',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/view/FluxoPrcEntrada.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuPortarias', 'FluxoPrcEntrada2', 'FluxoPrcEntrada2',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoComumController.js,/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoPrcEntrada2Controller.js',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/view/FluxoPrcEntrada2.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuPortarias', 'FluxoPrcSaida', 'FluxoPrcSaida', 
'/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoComumController.js,/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoPrcSaidaController.js',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/view/FluxoPrcSaida.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuPortarias', 'FluxoPanEntrada', 'FluxoPanEntrada', 
'/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoComumController.js,/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoPanEntradaController.js',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/view/FluxoPanEntrada.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuPortarias', 'FluxoPanSaida', 'FluxoPanSaida',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoComumController.js,/tosp/tosp/plugin/hardware/kernel/flowmessage/script/FluxoPanSaidaController.js',
'/tosp/tosp/plugin/hardware/kernel/flowmessage/view/FluxoPanSaida.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuPortarias', 'FluxoFerrovia', 'FluxoFerrovia',
'/tosp/tosp/plugin/celulose/kernel/fluxoferrovia/script/FluxoFerroviaController.js',
'/tosp/tosp/plugin/celulose/kernel/fluxoferrovia/view/ProcessarFluxoFerrovia.jsp', 'ADMINISTRADOR'); 

CALL EMAP.PKG_MENUS.CRIAR_MENU_ITEM('5', null, 'Getin', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuGetin', 'Tools', 'ManutenirGetin',
'/tosp/tosp/plugin/programacaonavio/generic/getin/script/ManutenirGetinController.js',
'/tosp/tosp/plugin/programacaonavio/generic/getin/view/ManutenirGetin.jsp', 'ADMINISTRADOR');

CALL EMAP.pkg_menus.criar_menu_item('5', 'menuDop', 'Celulose', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5', 'menuCelulose', 'ViagemTrem', 'ManutenirViagemTrem',
'/tosp/tosp/plugin/celulose/kernel/viagemtrem/script/ManutenirViagemTremController.js',
'/tosp/tosp/plugin/celulose/kernel/viagemtrem/view/ManutenirViagemTrem.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5', 'menuCelulose', 'EtiquetaViagem', 'ManutenirEtiquetaViagem',
'/tosp/tosp/plugin/celulose/kernel/etiquetaviagem/script/ManutenirEtiquetaViagemController.js',
'/tosp/tosp/plugin/celulose/kernel/etiquetaviagem/view/ManutenirEtiquetaViagem.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5', 'menuCelulose', 'FluxoCargaGeral', 'ManutenirFluxoCargaGeral',
'/tosp/tosp/plugin/hardware/kernel/fluxocargageral/script/ManutenirFluxoCargaGeralController.js',
'/tosp/tosp/plugin/hardware/kernel/fluxocargageral/view/ManutenirFluxoCargaGeral.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5', 'menuCelulose', 'VincularNotaNavio', 'ManutenirVincularNotaNavio',
'/tosp/tosp/plugin/celulose/kernel/vinculonotanavio/script/ManutenirVinculoNotaNavioController.js',
'/tosp/tosp/plugin/celulose/kernel/vinculonotanavio/view/ManutenirVinculoNotaNavio.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuGetin', 'RelatorioCosid', 'ManutenirRelatorioCosid',
'/tosp/tosp/plugin/comun/generic/relatorio/script/ManutenirRelatorioController.js',
'/tosp/tosp/plugin/comun/generic/relatorio/view/ManutenirRelatorio.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuRelatoriosEmap', 'RelatorioDiversos', 'RelatorioDiversos',
'/tosp/tosp/plugin/hardware/kernel/relatorios/script/RelatorioDiversosController.js',
'/tosp/tosp/plugin/hardware/kernel/relatorios/view/RelatorioDiversos.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuRelatoriosEmap', 'RelatorioContainer', 'RelatorioContainer',
'/tosp/tosp/plugin/hardware/kernel/relatorios/script/RelatorioContainerController.js',
'/tosp/tosp/plugin/hardware/kernel/relatorios/view/RelatorioContainer.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuPortarias', 'FluxoCopiSaida', 'FluxoCopiSaida',
'/tosp/tosp/plugin/hardware/kernel/fluxopan/script/PanComumController.js,/tosp/tosp/plugin/hardware/kernel/fluxopan/script/FluxoCopiSaidaController.js',
'/tosp/tosp/plugin/hardware/kernel/fluxopan/view/FluxoCopiSaida.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuPortarias', 'FluxoEntradaPan1', 'FluxoEntradaPan1',
'/tosp/tosp/plugin/hardware/kernel/fluxopan/script/PanComumController.js,/tosp/tosp/plugin/hardware/kernel/fluxopan/script/FluxoEntradaPan1Controller.js',
'/tosp/tosp/plugin/hardware/kernel/fluxopan/view/FluxoEntradaPan1.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuPortarias', 'FluxoEntradaPan2', 'FluxoEntradaPan2',
'/tosp/tosp/plugin/hardware/kernel/fluxopan/script/PanComumController.js,/tosp/tosp/plugin/hardware/kernel/fluxopan/script/FluxoEntradaPan2Controller.js',
'/tosp/tosp/plugin/hardware/kernel/fluxopan/view/FluxoEntradaPan2.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuPortarias', 'FluxoSaidaPan1', 'FluxoSaidaPan1',
'/tosp/tosp/plugin/hardware/kernel/fluxopan/script/PanComumController.js,/tosp/tosp/plugin/hardware/kernel/fluxopan/script/FluxoSaidaPan1Controller.js',
'/tosp/tosp/plugin/hardware/kernel/fluxopan/view/FluxoSaidaPan1.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuPortarias', 'FluxoSaidaPan2', 'FluxoSaidaPan2',
'/tosp/tosp/plugin/hardware/kernel/fluxopan/script/PanComumController.js,/tosp/tosp/plugin/hardware/kernel/fluxopan/script/FluxoSaidaPan2Controller.js',
'/tosp/tosp/plugin/hardware/kernel/fluxopan/view/FluxoSaidaPan2.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuGesep', 'AutorizacaoEmap', 'AutorizacaoEmap',
'/tosp/tosp/plugin/comun/generic/autorizacaoemap/script/AutorizacaoEmapController.js',
'/tosp/tosp/plugin/comun/generic/autorizacaoemap/view/ManutenirAutorizacaoEmap.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5', 'menuCelulose', 'PassagemNivel', 'ManutenirPassagemNivel',
'/tosp/tosp/plugin/celulose/kernel/passagemnivel/script/ManutenirTremAutorizacaoAcessoController.jsp',
'/tosp/tosp/plugin/celulose/kernel/passagemnivel/view/ManutenirTremAutorizacaoAcesso.jsp', 'ADMINISTRADOR');

update aut.recursomenu set conome = 'menuSuporte' where id = 3117;-- previous menuGetin
update aut.recurso set nome = 'Suporte' where id = 3117;

call emap.pkg_menus.excluir_submenu('menuSuporte', 'menuEmpresaUsuarioEmap', 5215);
call emap.pkg_menus.excluir_submenu('menuSuporte', 'menuReatracacaoNavio', 5375);
call emap.pkg_menus.excluir_submenu('menuCadastros', 'menuServicoBordo', 3482);
call emap.pkg_menus.excluir_submenu('menuDop', 'menuPedidoAtracacao', 3049);
call emap.pkg_menus.excluir_submenu('menuDop', 'menuMarcacaoManobra', 3067);
call emap.pkg_menus.excluir_submenu('menuDop', 'menuPlanoAtracacao', 3522);
call emap.pkg_menus.excluir_submenu('menuDop', 'menuIPMGranelSolido', 3051);

CALL EMAP.PKG_MENUS.CRIAR_MENU_ITEM('5', 'menuDop', 'NavioItem', 'ADMINISTRADOR,COORDENADOR CCO,GUARDA PORTUARIO,INSPETORIA,CCO,FINANCEIRO,AUDITORIA,VISUALIZACAO PEDIDO,PLANEJADOR,CONFERENTES');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuCadastros', 'EmpresaUsuarioEmap', 'ConsultaEmpresaUsuario',
'/tosp/tosp/plugin/comun/generic/empresausuario/script/ConsultaEmpresaUsuarioController.js',
'/tosp/tosp/plugin/comun/generic/empresausuario/view/ConsultaEmpresaUsuario.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuNavioItem', 'PedidoAtracacao', 'ManutenirPedidoAtracacao',
'/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacao/script/ManutenirPedidoAtracacaoController.js,/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacao/script/ItemPedidoController.js,/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacao/script/TarifaPedidoController.js,/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacao/script/BloqueioPedidoController.js,/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacao/script/ArquivoPedidoAtracacaoController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacao/view/ManutenirPedidoAtracacao.jsp', 'AUDITORIA,VISUALIZACAO PEDIDO,INSPETORIA,CCO,CONFERENTES,PLANEJADOR,ADMINISTRADOR,FINANCEIRO,COORDENADOR CCO');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuNavioItem', 'ServicoBordo', 'ManutenirServicoBordo',
'/tosp/tosp/plugin/programacaonavio/kernel/servicobordo/script/ManutenirServicoBordoController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/servicobordo/view/ManutenirServicoBordo.jsp', 'GUARDA PORTUARIO,INSPETORIA,INSPETORIA,CCO,ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuNavioItem', 'MarcacaoManobra', 'ManutenirMarcacaoManobra',
'/tosp/tosp/plugin/programacaonavio/kernel/planomanobra/script/ManutenirMarcacaoManobraController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/planomanobra/view/ManutenirMarcacaoManobra.jsp', 'AUDITORIA,CCO,PLANEJADOR,ADMINISTRADOR,COORDENADOR CCO');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuNavioItem', 'IPMGranelSolido', 'ManutenirIPMGranelSolido',
'/tosp/tosp/plugin/programacaonavio/kernel/planomovimentacao/script/ManutenirIPMGranelSolidoController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/planomovimentacao/view/ManutenirIPMGranelSolido.jsp', 'ADMINISTRADOR,CCO,COORDENADOR CCO,PLANEJADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuNavioItem', 'PlanoAtracacao', 'ManutenirPlanoAtracacao',
'/tosp/tosp/plugin/programacaonavio/kernel/planoatracacao/script/ManutenirPlanoAtracacaoController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/planoatracacao/view/ManutenirPlanoAtracacao.jsp', 'ADMINISTRADOR,CCO,PLANEJADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5', 'menuNavioItem', 'ReatracacaoNavio', 'ManutenirReatracacaoNavio',
'/tosp/tosp/plugin/programacaonavio/kernel/reatracacaonavio/script/ManutenirReatracacaoNavioController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/reatracacaonavio/view/ManutenirReatracacaoNavio.jsp', 'ADMINISTRADOR,COORDENADOR CCO');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5', 'menuSuporte', 'AlteracaoBilhete', 'ManutenirAlteracaoBilhete',
'/tosp/tosp/plugin/programacaonavio/generic/suporte/bilhete/script/ManutenirAlteracaoBilheteController.js',
'/tosp/tosp/plugin/programacaonavio/generic/suporte/bilhete/view/ManutenirAlteracaoBilhete.jsp', 'ADMINISTRADOR,COORDENADOR CCO');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5', 'menuSuporte', 'NotaCobrancaSuporte', 'NotaCobrancaSuporte',
'/tosp/tosp/plugin/programacaonavio/generic/suporte/notacobranca/script/NotaCobrancaSuporteController.js',
'/tosp/tosp/plugin/programacaonavio/generic/suporte/notacobranca/view/NotaCobrancaSuporte.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5','menuCadastros', 'LinhaEmap', 'ManutenirLinha',
'/tosp/tosp/plugin/comun/generic/linha/script/ManutenirLinhaController.js',
'/tosp/tosp/plugin/comun/generic/linha/view/ManutenirLinha.jsp', 'ADMINISTRADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('5', 'menuSuporte', 'CoplaSuporte', 'CoplaSuporte',
'/tosp/tosp/plugin/programacaonavio/generic/suporte/copla/script/CoplaSuporteController.js',
'/tosp/tosp/plugin/programacaonavio/generic/suporte/copla/view/ManutenirCoplaSuporte.jsp', 'ADMINISTRADOR');
