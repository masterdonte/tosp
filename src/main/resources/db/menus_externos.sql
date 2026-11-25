
------------------------- MENU EMAP -------------------------
insert into AUT.RECURSO(ID, DESCRICAO, NOME, APLICACAOID, PLUGINID, CLASSE, ESTADO, CREATED, COUSERIDCRE) 
values (AUT.RECURSO_SEQ.nextval, null, 'PluginsPortal', '6', null, '1', '1', sysdate, '1');

insert into AUT.RECURSOMENU (ID,CONOME,CONTROLLERLINK,ORDEM,TIPO,TIPOJANELA,RECURSOMENUID) 
values (AUT.RECURSO_SEQ.CURRVAL, 'menuPluginsPortal', null,'2', '0', null, null);

--SELECT id FROM AUT.PERFIL WHERE NOME in ('AGENCIA', 'OPERADOR', 'CLIENTE')
INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)
VALUES(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL, 
(SELECT id FROM AUT.PERFIL WHERE NOME = 'AGENCIA'), SYSDATE, 1);

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)
VALUES(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL, 
(SELECT id FROM AUT.PERFIL WHERE NOME = 'OPERADOR'), SYSDATE, 1);

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)
VALUES(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT id FROM AUT.PERFIL WHERE NOME = 'CLIENTE'), SYSDATE, 1);

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)
VALUES(AUT.PERFILITEM_SEQ.NEXTVAL,0, 2472/*codigo do id ==> select * from AUT.RECURSOMENU  where CONOME = 'menuPluginsPortal';*/,
(SELECT id FROM AUT.PERFIL WHERE NOME = 'OGMOMIRC'), SYSDATE, 1);

--criar a comessage no sistema menuPluginsPortal
--CALL EMAP.PKG_TOSP_UTILS.CRIAR_COMESSAGE('menuPluginsPortal', 'EMAP', 'EMAP', 2);


---------------------SUBMENUS---------------------

--- PI Club
CALL EMAP.PKG_TOSP_UTILS.CRIAR_SUBMENU_EXTERNO(
'6','menuPluginsPortal', 'PIClub', 'ManutenirPiclub',
'/tosp/tosp/plugin/comun/generic/piclub/script/ManutenirPiclubController.js',
'/tosp/tosp/plugin/comun/generic/piclub/view/ManutenirPiclub.jsp',
'PI Club', 'PI Club');

--- PLANO DE MOVIEMNTACAO
CALL EMAP.PKG_TOSP_UTILS.CRIAR_SUBMENU_EXTERNO(
'6','menuPluginsPortal', 'IPMGranelSolidoPortal', 'ManutenirIPMGranelSolidoPortal',
'/tosp/tosp/plugin/programacaonavio/kernel/planomovimentacaoportal/script/ManutenirIPMGranelSolidoController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/planomovimentacaoportal/view/ManutenirIPMGranelSolido.jsp',
'Plano Movimentação', 'Movement Planning');

CALL EMAP.PKG_TOSP_UTILS.CRIAR_SUBMENU_EXTERNO(
'6','menuPluginsPortal', 'MarcacaoManobra', 'ManutenirMarcacaoManobraPortal',
'/tosp/tosp/plugin/programacaonavio/kernel/planomanobraportal/script/ManutenirMarcacaoManobraController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/planomanobraportal/view/ManutenirMarcacaoManobra.jsp',
'Marcação Manobra', 'Marcação Manobra');

--- PEDIDO DE ATRACACAO --- Foi colocado na ordem 1 sendo que o primeiro eh 0

insert into AUT.RECURSO (ID,DESCRICAO,NOME,APLICACAOID,PLUGINID,CLASSE,ESTADO,CREATED,COUSERIDCRE) 
values (AUT.RECURSO_SEQ.nextval, null, 'MenuPedidoAtracacaoPortal', '6', null, '0', '1', sysdate, '1');

insert into AUT.RECURSOMENU (ID,CONOME,CONTROLLERLINK,ORDEM,TIPO,TIPOJANELA,RECURSOMENUID) 
values (AUT.RECURSO_SEQ.CURRVAL, 'menuPedidoAtracacaoPortal', '#ManutenirPedidoAtracacaoPortal','1','2','0',
(select id from aut.recursomenu where conome = 'menuPluginsPortal'));

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)VALUES
(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT max(id) FROM AUT.PERFIL WHERE NOME = 'AGENCIA'), SYSDATE, 1);

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)VALUES
(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT max(id) FROM AUT.PERFIL WHERE NOME = 'OPERADOR'), SYSDATE, 1);

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)VALUES
(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT max(id) FROM AUT.PERFIL WHERE NOME = 'CLIENTE'), SYSDATE, 1);

insert into AUT.RECURSOCONTROLLER (ID,NOME,RECURSOMENUID,CREATED,COUSERIDCRE)
values (AUT.RECURSOCONTROLLER_SEQ.nextval,
'/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacaoportal/script/ManutenirPedidoAtracacaoPortalController.js',
(select max(id) from AUT.RECURSOMENU where  CONOME = 'menuPedidoAtracacaoPortal'), sysdate,'1');

insert into AUT.RECURSOCONTROLLER (ID,NOME,RECURSOMENUID,CREATED,COUSERIDCRE)
values (AUT.RECURSOCONTROLLER_SEQ.nextval,
'/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacaoportal/script/BloqueioPedidoPortalController.js',
(select max(id) from AUT.RECURSOMENU where  CONOME = 'menuPedidoAtracacaoPortal'), sysdate,'1');

insert into AUT.RECURSOCONTROLLER (ID,NOME,RECURSOMENUID,CREATED,COUSERIDCRE)
values (AUT.RECURSOCONTROLLER_SEQ.nextval,
'/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacaoportal/script/ItemPedidoPortalController.js',
(select max(id) from AUT.RECURSOMENU where  CONOME = 'menuPedidoAtracacaoPortal'), sysdate,'1');

insert into AUT.RECURSOCONTROLLER (ID,NOME,RECURSOMENUID,CREATED,COUSERIDCRE)
values (AUT.RECURSOCONTROLLER_SEQ.nextval,
'/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacaoportal/script/LiberacaoPedidoPortalController.js',
(select max(id) from AUT.RECURSOMENU where  CONOME = 'menuPedidoAtracacaoPortal'), sysdate,'1');

insert into AUT.RECURSOCONTROLLER (ID,NOME,RECURSOMENUID,CREATED,COUSERIDCRE)
values (AUT.RECURSOCONTROLLER_SEQ.nextval,
'/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacaoportal/script/TarifaPedidoPortalController.js',
(select max(id) from AUT.RECURSOMENU where  CONOME = 'menuPedidoAtracacaoPortal'), sysdate,'1');

insert into AUT.RECURSOCONTROLLER (ID,NOME,RECURSOMENUID,CREATED,COUSERIDCRE)
values (AUT.RECURSOCONTROLLER_SEQ.nextval,
'/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacaoportal/script/ArquivoPedidoAtracacaoPortalController.js',
(select max(id) from AUT.RECURSOMENU where  CONOME = 'menuPedidoAtracacaoPortal'), sysdate,'1');

----------------------------------- TELA-------------------------------

insert into AUT.RECURSO (ID,DESCRICAO,NOME,APLICACAOID,PLUGINID,CLASSE,ESTADO,CREATED,COUSERIDCRE) 
values (AUT.RECURSO_SEQ.nextval, null, 'telaPedidoAtracacaoPortal', '6', null, '0', '1', sysdate, '1');

INSERT INTO AUT.RECURSOTELA (ID,IDENTIFICACAO) VALUES
 (AUT.RECURSO_SEQ.CURRVAL,'/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacaoportal/view/ManutenirPedidoAtracacaoPortal.jsp');

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)VALUES
(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT max(id) FROM AUT.PERFIL WHERE NOME = 'AGENCIA'), SYSDATE, 1);

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)VALUES
(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT max(id) FROM AUT.PERFIL WHERE NOME = 'CLIENTE'), SYSDATE, 1);

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)VALUES
(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT max(id) FROM AUT.PERFIL WHERE NOME = 'OPERADOR'), SYSDATE, 1);

CALL EMAP.PKG_TOSP_UTILS.CRIAR_COMESSAGE('menuPedidoAtracacaoPortal', 'Pedido de Atracação', 'Request Mooring', 2);

-------------------------------LINE UP MENU SEM LINK EXT--------------------------------------------

insert into AUT.RECURSO(ID, DESCRICAO, NOME, APLICACAOID, PLUGINID, CLASSE, ESTADO, CREATED, COUSERIDCRE) 
values (AUT.RECURSO_SEQ.nextval, null, 'EmapLineUpExt', '6'/*AUTOM.US*/, null, '1', '1', sysdate, '1');

insert into AUT.RECURSOMENU (ID,CONOME,CONTROLLERLINK,ORDEM,TIPO,TIPOJANELA,RECURSOMENUID) 
values (AUT.RECURSO_SEQ.CURRVAL, 'menuEmapLineUpExt', null,'4', '1', null, (select id from aut.recursomenu where conome = 'menuPluginsPortal'));

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)VALUES
(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT max(id) FROM AUT.PERFIL WHERE NOME = 'AGENCIA'), SYSDATE, 1);

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)VALUES
(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT max(id) FROM AUT.PERFIL WHERE NOME = 'OPERADOR'), SYSDATE, 1);

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)VALUES
(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT max(id) FROM AUT.PERFIL WHERE NOME = 'CLIENTE'), SYSDATE, 1);

CALL EMAP.PKG_TOSP_UTILS.CRIAR_COMESSAGE('menuEmapLineUpExt', 'Line Up', 'Line Up', 2);
-----------------------------------------------------------------------------------------

-------------------------------- CONSULTAR LINEUP EXT---------------------------------------

insert into AUT.RECURSO (ID,DESCRICAO,NOME,APLICACAOID,PLUGINID,CLASSE,ESTADO,CREATED,COUSERIDCRE) 
values (AUT.RECURSO_SEQ.nextval, null, 'SubMenuLineUpConsultarExt', '6'/*AUTOM.US*/, null, '0', '1', sysdate, '1');

insert into AUT.RECURSOMENU (ID,CONOME,CONTROLLERLINK,ORDEM,TIPO,TIPOJANELA,RECURSOMENUID) 
values (AUT.RECURSO_SEQ.CURRVAL, 'subMenuConsultarLineUpExt', '#ConsultarEmapLineUp','1','2'/*tipo 2=link*/,'0',
(select id from aut.recursomenu where conome = 'menuEmapLineUpExt'));

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)VALUES
(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT max(id) FROM AUT.PERFIL WHERE NOME = 'AGENCIA'), SYSDATE, 1);

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)VALUES
(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT max(id) FROM AUT.PERFIL WHERE NOME = 'OPERADOR'), SYSDATE, 1);

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)VALUES
(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT max(id) FROM AUT.PERFIL WHERE NOME = 'CLIENTE'), SYSDATE, 1);

insert into AUT.RECURSOCONTROLLER (ID,NOME,RECURSOMENUID,CREATED,COUSERIDCRE)
values (AUT.RECURSOCONTROLLER_SEQ.nextval,
'/tosp/tosp/plugin/programacaonavio/kernel/lineup/script/ConsultarEmapLineUpController.js',
(select max(id) from AUT.RECURSOMENU where  CONOME = 'subMenuConsultarLineUpExt'), sysdate,'1');

insert into AUT.RECURSO (ID,DESCRICAO,NOME,APLICACAOID,PLUGINID,CLASSE,ESTADO,CREATED,COUSERIDCRE) 
values (AUT.RECURSO_SEQ.nextval, null, 'telaConsultarLineUpExt', '6', null, '0', '1', sysdate, '1');

INSERT INTO AUT.RECURSOTELA (ID,IDENTIFICACAO) VALUES
 (AUT.RECURSO_SEQ.CURRVAL,'/tosp/tosp/plugin/programacaonavio/kernel/lineup/view/ConsultarEmapLineUp.jsp');

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)VALUES
(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT max(id) FROM AUT.PERFIL WHERE NOME = 'AGENCIA'), SYSDATE, 1);

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)VALUES
(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT max(id) FROM AUT.PERFIL WHERE NOME = 'OPERADOR'), SYSDATE, 1);

INSERT INTO AUT.PERFILITEM (ID, MODO, RECURSOID, PERFILID, CREATED, COUSERIDCRE)VALUES
(AUT.PERFILITEM_SEQ.NEXTVAL,0, AUT.RECURSO_SEQ.CURRVAL,
(SELECT max(id) FROM AUT.PERFIL WHERE NOME = 'CLIENTE'), SYSDATE, 1);

CALL EMAP.PKG_TOSP_UTILS.CRIAR_COMESSAGE('subMenuConsultarLineUpExt', 'Consultar', 'Consult', 2);

--criar o grupo ogmomirc
--criar o perfil ogmomirc
--criar o comessages abaixo
--criar o EMAP.PKG_MENUS.CRIAR_MENU_ITEM('6', 'menuPluginsPortal', 'RelatoriosEmapPortal', 'OPERADOR,OGMOMIRC');
CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('6','menuPluginsPortal', 'RelatorioPesagemPortal', 'RelatorioPesagem',
'/tosp/tosp/plugin/hardware/kernel/relatorios/script/RelatorioPesagemController.js',
'/tosp/tosp/plugin/hardware/kernel/relatorios/view/RelatorioPesagem.jsp', 'OPERADOR,OGMOMIRC');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('6','menuPluginsPortal', 'VistoriaEmapPortal', 'VistoriaEmap',
'/tosp/tosp/plugin/comun/generic/vistoria/script/ManutenirVistoriaController.js',
'/tosp/tosp/plugin/comun/generic/vistoria/view/ManutenirVistoria.jsp', 'TRANSPORTADORA');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('6','menuPluginsPortal', 'PedidoFundeioPortal', 'ManutenirPedidoFundeio',
'/tosp/tosp/plugin/programacaonavio/kernel/pedidofundeio/script/ManutenirPedidoFundeioController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/pedidofundeio/view/ManutenirPedidoFundeio.jsp', 'AGENCIA');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('6','menuPluginsPortal', 'PedidoAtracacaoPortal', 'ManutenirPedidoAtracacao',
'/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacao/script/ManutenirPedidoAtracacaoController.js,/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacao/script/ItemPedidoController.js,/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacao/script/TarifaPedidoController.js,/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacao/script/BloqueioPedidoController.js,/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacao/script/LiberacaoPedidoController.js,/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacao/script/ArquivoPedidoAtracacaoController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/pedidoatracacao/view/ManutenirPedidoAtracacao.jsp', 'AGENCIA,CLIENTE,OPERADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('6','menuPluginsPortal', 'PedidoFundeioPortal', 'ManutenirPedidoFundeio',
'/tosp/tosp/plugin/programacaonavio/kernel/pedidofundeio/script/ManutenirPedidoFundeioController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/pedidofundeio/view/ManutenirPedidoFundeio.jsp', 'AGENCIA');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('6','menuPluginsPortal', 'MigracaoJanelaPortal', 'ManutenirMigracaoJanela',
'/tosp/tosp/plugin/migracaojanela/kernel/script/ManutenirMigracaoJanelaController.js',
'/tosp/tosp/plugin/migracaojanela/kernel/view/ManutenirMigracaoJanela.jsp', 'OPERADOR');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('6','menuPluginsPortal', 'FluxoNavioPortal', 'ProcessarFluxoNavio',
'/tosp/tosp/product/alm/nucleus/segregated/fluxo/script/ProcessarFluxoNavioController.js',
'/tosp/tosp/product/alm/nucleus/segregated/fluxo/view/ProcessarFluxoNavio.jsp', 'OPERADOR');

CALL EMAP.PKG_MENUS.CRIAR_MENU_ITEM('6', 'menuPluginsPortal', 'PatioTriagem', 'PATIO TRIAGEM');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('6','menuPatioTriagem', 'VeiculoTriagemPortal', 'ManutenirVeiculo',
'/tosp/tosp/product/alm/nucleus/generic/transportes/veiculo/script/ManutenirVeiculoController.js,/tosp/tosp/product/alm/nucleus/generic/transportes/veiculo/script/CadastrarVeiculoController.js',
'/tosp/tosp/product/alm/nucleus/generic/transportes/veiculo/view/ManutenirVeiculo.jsp', 'PATIO TRIAGEM');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('6','menuPatioTriagem', 'VistoriaTriagemPortal', 'VistoriaEmap',
'/tosp/tosp/plugin/comun/generic/vistoriaemap/script/ManutenirVistoriaEmapController.js',
'/tosp/tosp/plugin/comun/generic/vistoriaemap/view/ManutenirVistoriaEmap.jsp', 'PATIO TRIAGEM');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('6','menuPatioTriagem', 'AutorizacaoTriagemPortal', 'ManutenirAutorizacao',
'/tosp/tosp/product/alm/nucleus/segregated/autorizacao/script/ManutenirAutorizacaoController.js,/tosp/tosp/product/alm/nucleus/segregated/autorizacao/script/CadastrarAutorizacaoTipoController.js,/tosp/tosp/product/alm/nucleus/segregated/autorizacao/script/CadastrarAutorizacaoController.js',
'/tosp/tosp/product/alm/nucleus/segregated/autorizacao/view/ManutenirAutorizacao.jsp', 'PATIO TRIAGEM');

CALL EMAP.PKG_MENUS.EXCLUIR_SUBMENU('MENUPATIOTRIAGEM', 'MENUVEICULOTRIAGEMPORTAL', 3637);

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('6','menuPatioTriagem', 'VeiculoTriagemPortal', 'ManutenirVeiculoPartnerEmap',
'/tosp/tosp/plugin/comun/generic/transportesEmap/script/ManutenirVeiculoPartnerEmap.js',
'/tosp/tosp/plugin/comun/generic/transportesEmap/view/ManutenirVeiculoPartnerEmap.jsp', 'PATIO TRIAGEM');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('6','menuPatioTriagem', 'MotoristaTriagemPortal', 'ManutenirMotorista',
'/tosp/tosp/product/alm/nucleus/generic/colaboradores/motorista/script/ManutenirMotoristaController.js,/tosp/tosp/product/alm/nucleus/generic/colaboradores/orgoperacional/script/BuscarOrgOperacionalController.js',
'/tosp/tosp/product/alm/nucleus/generic/colaboradores/motorista/view/ManutenirMotorista.jsp', 'PATIO TRIAGEM');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('6','menuPluginsPortal', 'ServicoBordoPortal', 'ManutenirServicoBordo',
'/tosp/tosp/plugin/programacaonavio/kernel/servicobordo/script/ManutenirServicoBordoController.js',
'/tosp/tosp/plugin/programacaonavio/kernel/servicobordo/view/ManutenirServicoBordo.jsp', 'SERVICO BORDO');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('6', 'menuCelulosePortal', 'PassagemNivelPortal', 'ManutenirPassagemNivel',
'/tosp/tosp/plugin/celulose/kernel/passagemnivel/script/ManutenirTremAutorizacaoAcessoController.js',
'/tosp/tosp/plugin/celulose/kernel/passagemnivel/view/ManutenirTremAutorizacaoAcesso.jsp', 'CELULOSE,OPERADORES MECANIZADOS');

CALL EMAP.PKG_MENUS.CRIAR_SUBMENU('6','menuPatioTriagem', 'VeiculoPartner', 'ManutenirVeiculoPartner',
'/tosp/tosp/product/alm/nucleus/generic/transportes/veiculo/script/ManutenirVeiculoPartnerController.js',
'/tosp/tosp/product/alm/nucleus/generic/transportes/veiculo/view/ManutenirVeiculoPartner.jsp', 'PATIO - TRIAGEM,AUTORIZAÇÃO - COPI');