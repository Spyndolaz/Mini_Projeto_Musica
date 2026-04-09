const url = "http://localhost:8080/streaming"

function salvar(){
   const musica = {
       nome: document.getElementById("nome").value,
       artista: document.getElementById("artista").value,
       genero: document.getElementById("genero").value,
       duracao: parseInt(document.getElementById("duracao").value),
       anoLancamento: parseInt(document.getElementById("anoLancamento").value),
       token: document.getElementById("token").value
   };
   //pega a informação JSON do HTML e springfica a informação pra poder ser lida
     fetch(url, {method: "POST", headers: {"Content-Type":"application/json"}, body: JSON.stringify(musica)}).then(() => listar());

}
function listar(){
    fetch(url)
    .then(res => res.json())
    .then(dados => {
        const lista = document.getElementById("lista");
        lista.innerHTML = "";

    dados.forEach(musica => {
    const li = document.createElement("li");
    li.innerText = `${musica.nome} - ${musica.artista} - ${musica.genero}`;
    lista.appendChild(li);
    });
    });
}