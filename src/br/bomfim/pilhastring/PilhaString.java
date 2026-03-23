package br.bomfim.pilhastring;

public class PilhaString {

		
		No topo;
		public boolean pilhaVazia() {
			return (topo==null) ? true: false;
		}

		 public void push  (String e) {
			No elemento = new No(); //cria um nó dentro da fila
			elemento.dado = e; //coloca o dado dentro do nó
			if (pilhaVazia()) {
				topo = elemento;
			} else {
			elemento.anterior = topo; //define o topo(que ainda mão é o dado inserido) como número anterior (ao dado inserido)
			topo = elemento;
			}
			
			
		}
		 
		 public String pop () throws Exception {
			 
			 if(pilhaVazia()) {
				 throw new Exception ("Não há elementos para desempilhar");
			 }
			 String valor = topo.dado; 
			 topo = topo.anterior;
			 return valor;
		 }
		 
		 public String top () throws Exception {
			 
			 if(pilhaVazia()) {
				 throw new Exception ("Não há elementos para desempilhar");
			 }
			 String top = topo.dado; 
			 return top;
		 }
		
		 
		 public int tamanho() throws Exception {
			 
			 int cont =0;
			 if (pilhaVazia() == false) {
				 No auxiliar = topo;
				 cont = 1;
				 
				 while(auxiliar.anterior != null) {
					 cont++;
					 auxiliar = auxiliar.anterior;
				 }
			 }
			 return cont;
		 }
		
	}


