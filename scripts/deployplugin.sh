#!/bin/bash

PROJECT_ROOT="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)" || exit 1
cd -- "$PROJECT_ROOT" || exit 1

DEPLO="$PROJECT_ROOT/target"
BRANCH=$(git branch --show-current 2>/dev/null) || BRANCH="nao eh um repositorio git"
JAR=cosid_admin-prognav.jar

function criar_plugin(){
	#para rodar o comando sem baixar as dependencias, basta colocar o comando -o após o mvn. Ex: mvn -o clean install -DskipTests
	#colocar o -o caso as dependencias ja existam no repositorio do maven local
	#baixar os sources, basta ir na pasta do projeto e rodar o comando  => mvn dependency:sources	
	git pull
	mvn clean package -Pplugin-jar
}

read -p "Informe o ambiente para atualizacao do plugin:(homo, prod): " comando
			
if [ ! -z $comando ]
then	
    case $comando in
			homo) # 10.10.1.86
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
	
	criar_plugin

	if [ ! -f $DEPLO/$JAR ]
	then
		echo "O arquivo de plugin não encontrado"
		exit 1 #sai do script
	else
		echo "O arquivo de plugin foi criado"
	fi
		
	for ip in $list; do
		echo "Executando atualizacao para o ip $ip"
		scp $DEPLO/$JAR root@$ip:/home/jboss/jbosseap/standalone/lib/ext
						
		ssh root@$ip 'service jbosseap restart'
				
		echo "Fim execucao para o ip $ip"
	done	
	
	echo "#### FIM DEPLOY PLUGIN => BRANCH: $BRANCH ####"	
else
    echo "Ambiente não informado!"
fi
