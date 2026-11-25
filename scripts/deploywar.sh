#!/bin/bash
PROJECT_ROOT="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)" || exit 1
cd -- "$PROJECT_ROOT" || exit 1

TOSP=/c/dev/files/deploy/tosp.war
AUDT=$(pwd)/src/main/resources/tosp.xml
WEBF=$(pwd)/src/main/webapp/WEB-INF/web.xml
SECR=$(pwd)/src/main/resources/META-INF/spring/tosp-spring-security.xml

if [ ! -f $TOSP ]
then
	echo "O arquivo de deploy não existe no diretório"
	exit 1 #sai do script
fi

function deployServidor(){
scp $TOSP $AUDT $WEBF $SECR root@$1:/home/arquivos
ssh root@$1 << EOF
	service jbosseap stop
	cd /home/arquivos
	rm -rf tosp/
	mkdir tosp	
	unzip tosp.war -d tosp/
	rm -rf tosp/WEB-INF/lib/hardware.jar
	cp /home/jboss/jbosseap/standalone/data/tosp/plugins/jboss-deployment-structure.xml tosp/WEB-INF/
	cp tosp.xml tosp/WEB-INF/classes
	cp web.xml tosp/WEB-INF
	cp tosp-spring-security.xml tosp/WEB-INF/classes/META-INF/spring
	cd /home/jboss/jbosseap/standalone/deployments/
	rm -rf tosp.war* ../tmp/*
	mkdir tosp.war
	cp -R /home/arquivos/tosp/* tosp.war/
	service jbosseap start
	cd /home/arquivos
	rm -rf tosp*
EOF
} 

read -p "Infore o ambiente:(homo, prod): " comando

if [ ! -z $comando ]
then	
    case $comando in
			homo)
			list='10.10.1.86'
			;;
			prod)
			list='172.16.10.204 172.16.10.205 172.16.10.206'
			;;			
			*)
			echo "O parâmetro passado não é válido"
			exit 1
			;;
	esac
	
	for ip in $list; do
		echo "Executando deploy para o ip $ip"	
				
		deployServidor $ip
		
		echo "Fim execucao deploy para o ip $ip"
	done
		
	echo "#### FIM DEPLOY WAR####"	
else
    echo "Ambiente não informado!"
fi
