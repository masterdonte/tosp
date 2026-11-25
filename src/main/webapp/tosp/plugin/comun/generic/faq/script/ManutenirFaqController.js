// =========================
// BOTÃO FLUTUANTE DE AJUDA 
// =========================
(function() {
    // Ajuste esta URL conforme o ambiente (homolog/produção)
    var URL_AJUDA = 'http://faq.portodoitaqui.com/#book=147';

    var botao = document.createElement('div');
    botao.id = 'botao-ajuda-flutuante';
    botao.innerHTML = '💬';
    botao.title = 'Central de Ajuda';

    var css = document.createElement('style');
    css.type = 'text/css';
    css.innerHTML = `
        #botao-ajuda-flutuante {
            position: fixed;
            bottom: 50px;
            right: 20px;
            width: 56px;
            height: 56px;
            border-radius: 50%;
            background-color: #1f93ff;
            color: #fff;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 26px;
            cursor: pointer;
            box-shadow: 0 2px 8px rgba(0,0,0,0.25);
            z-index: 9999;
            transition: transform 0.2s ease;
        }
        #botao-ajuda-flutuante:hover {
            transform: scale(1.08);
        }
		
		div.driver-popover {
		    width: 420px;
		    max-width: calc(100vw - 40px);
		    padding: 24px;
		    box-sizing: border-box;
		}
		
    `;
    document.head.appendChild(css);

    botao.addEventListener('click', function() {
        window.open(URL_AJUDA, '_blank');
        // Se preferir redirecionar na mesma aba, troque a linha acima por:
        // window.location.href = URL_AJUDA;
    });

    document.body.appendChild(botao);
})();


// =========================================================================
// ONBOARDING GLOBAL IMEDIATO (aponta o último passo para o botão de ajuda)
// =========================================================================
(function() {
    var versaoPlugin = '15.1.0'; // Atualize a versão para testar novamente
    var storageKey = 'plugin_tour_global_' + versaoPlugin;

    if (localStorage.getItem(storageKey)) return;

    var linkCss = document.createElement('link');
    linkCss.rel = 'stylesheet';    
	linkCss.href = '/tosp/tosp/plugin/comun/generic/faq/script/dist/driver.css';
	//linkCss.href = 'https://cdn.jsdelivr.net/npm/driver.js@1.0.1/dist/driver.css';
	
    document.head.appendChild(linkCss);

    var scriptJs = document.createElement('script');    
	scriptJs.src = '/tosp/tosp/plugin/comun/generic/faq/script/dist/driver.js.iife.js';
	//scriptJs.src = 'https://cdn.jsdelivr.net/npm/driver.js@1.0.1/dist/driver.js.iife.js';

    scriptJs.onload = function() {
        rodarTour();
    };
    document.head.appendChild(scriptJs);

    function rodarTour() {
        if (document.getElementById('plugin-tour-executado')) return;
        var marcador = document.createElement('span');
        marcador.id = 'plugin-tour-executado';
        marcador.style.display = 'none';
        document.body.appendChild(marcador);

        const driver = window.driver.js.driver;

        // Seletor do novo botão de ajuda
        var seletorBotaoAjuda = '#botao-ajuda-flutuante';

        var steps = [
            {
                popover: {					
                    title: '🚀 Nova Central de Ajuda GETIN',
                    description: 'A área operacional agora conta com uma Central de Ajuda, uma iniciativa da GETIN que reúne orientações para situações operacionais recorrentes.'
                }
            }
        ];

        // Só adiciona o passo do botão se ele realmente existir na página
        if (document.querySelector(seletorBotaoAjuda)) {
            steps.push({
                element: seletorBotaoAjuda,
                popover: {
                    title: '💡 Central de Ajuda - FAQ',
                    description: 'Ficou alguma dúvida? Clique aqui a qualquer momento para acessar a Central de Ajuda - FAQ.'
                }
            });
        }

        const driverObj = driver({
            showProgress: true,
            nextBtnText: 'Próximo &rarr;',
            prevBtnText: '&larr; Anterior',
            doneBtnText: 'Concluir',
            steps: steps,
            onDestroyStarted: () => {
				// Só marca como "visto" se o usuário chegou até o último passo
        		// (clicou em "Concluir" ou avançou por todos os steps).
                if (!driverObj.hasNextStep()) {
            		localStorage.setItem(storageKey, 'true');
        		}
                driverObj.destroy();
            }
        });

        driverObj.drive();
    }
})();