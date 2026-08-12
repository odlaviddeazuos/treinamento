import java.util.ArrayList;
import java.util.Scanner;

    class livro{
        String nome;
        String tit; 
        int num;
        int ano;
    }
    class usuario{
        int cpf;
        int tele;
        String nome1;
    }
    class emprestimo {
        int id;
        int cad;
        boolean devo;
    }
    public class biblioteca {
    public static void main(String[] args){
        Scanner l = new Scanner(System.in);
        ArrayList<livro> lista = new ArrayList<>();
        ArrayList<usuario> usu = new ArrayList<>();
        ArrayList<emprestimo> empe = new ArrayList<>();
        int opcao;
    
        do{
            System.out.println("---MENU---");
            System.out.println("1-LIVRO");
            System.out.println("2-USUARIO");
            System.out.println("3-EMPRESTIMO");
            System.out.println("4-RELATORIO");
            System.out.println("5-EDIÇÃO");
            System.out.println("0-SAIR");
            System.out.println("OPÇÃO: ");
            opcao = l.nextInt();
            l.nextLine();
        switch(opcao){
            case 1: {
            livro liv = new livro();
            System.out.println("TITULO: ");
            liv.tit = l.nextLine();
            System.out.println("AUTOR: ");
            liv.nome = l.nextLine();
            System.out.println("ID: ");
            liv.num = l.nextInt();
            System.out.println("ANO DE LANÇAMENTO: ");
            liv.ano = l.nextInt();
            lista.add(liv);
            System.out.println("LIVRO CADASTRADO");
            break;
            }
            case 2: {
            usuario usua = new usuario();
            System.out.println("DIGITE SEU CPF: ");
            usua.cpf = l.nextInt();
            System.out.println("DIGITE SEU TELEFONE: ");
            usua.tele = l.nextInt();
            System.out.println("DIGITE SEU NOME: ");
            usua.nome1 = l.nextLine();
            usu.add(usua);
            break;
            }
            case 3:{
            emprestimo emp = new emprestimo();
            System.out.println("1-EMPRESTAR");
            System.out.println("2-DEVOLVER");
            int opcao2 = l.nextInt();
            l.nextLine();
            if (opcao2 == 1) {
            System.out.println("ID DO LIVRO: ");
            emp.id = l.nextInt();
            System.out.println("CPF DO USUARIO: ");
            emp.cad = l.nextInt();
            emp.devo = false;
            empe.add(emp);
            System.out.println("EMPRESTIMO CONCLUÍDO");
            }
            else if (opcao2==2){
            System.out.println("ID DO LIVRO PARA DEVOLUÇÃO: ");
            int id = l.nextInt();     
            boolean encontrado = false;
            for (int i = 0; i < empe.size(); i++){
            if (empe.get(i).id == id) {
            empe.get(i).devo = true;
            System.out.println("DEVOLVIDO COM SUCESSO!");
            encontrado = true;
            break;
            }
        }
            if (!encontrado) {
            System.out.println("ESSE LIVRO NÃO ESTA EMPRESTADO.");
        }
            break;
            }
            }
            case 4:{
            for (livro liv : lista) {
            System.out.println("TÍTULO: " + liv.tit + " AUTOR: " + liv.nome + " ANO DE LAÇAMENTO: " + liv.ano);
            }
            for (usuario usua : usu){
            System.out.println("CPF DO: " + usua.nome1  + " É " + usua.cpf + " SEU CONTATO É: " + usua.tele);    
            }
            int devo = 0;
            int empres = 0;
            System.out.println("EMPRÉSTIMOS");
            for(emprestimo emp : empe){
            String nomeUsu = "NÃO ENCONTRADO";
            for(usuario u : usu){
            if(u.cpf == emp.cad){
            nomeUsu = u.nome1;
            break;
            }
        }
            System.out.println("ID : " + emp.id);
            System.out.println("USUARIO  : " + nomeUsu);
            if(emp.devo){
            System.out.println("DEVOLVIDO");
            devo++;
        }   else{
            System.out.println("EMPRESTADO");
            empres++;
        }
    }
            System.out.println("EMPRESTADOS: " + empres);
            System.out.println("DEVOLVIDOS : " + devo);
            break;

}       
            case 5:{
            System.out.println("MODO EDIÇÃO");
            System.out.println("1-LIVRO");
            System.out.println("2-USUARO");
            System.out.println("3-EMPRESTIMO");
            int edi = l.nextInt();
            l.nextLine();
            switch(edi){
            case 1:{
            System.out.println("ID DO LIVRO: ");
            int id = l.nextInt();
            l.nextLine();
            boolean encontrado = false;
            for (livro liv : lista) {
            if (liv.num == id) {
            System.out.println("NOVO TITULO: ");
            liv.tit = l.nextLine();
            System.out.println("NOVO AUTOR: ");
            liv.nome = l.nextLine();
            System.out.println("NOVO ANO: ");
            liv.ano = l.nextInt();
            encontrado = true;
            System.out.println("ATUALIZADO");
            break;
    }
}
            if (!encontrado) {
            System.out.println("LIVRO NÃO ENCONTRADO.");
}
            break;
            }
            case 2:{
            System.out.println("CPF DO USUARIO: ");
            int cpf = l.nextInt();
            l.nextLine();
            boolean encontrado = false;
            for (usuario u : usu) {
            if (u.cpf == cpf) {
            System.out.println("NOVO NOME:");
            u.nome1 = l.nextLine();
            System.out.println("NOVO TELEFONE:");
            u.tele = l.nextInt();
            encontrado = true;
            System.out.println("ATUALIZADO!");
            break;
    }
}
            if (!encontrado) {
            System.out.println("NÃO ENCONTRADO.");
}
            break;
            }
            case 3:{
            System.out.println("ID DO LIVRO: ");
            int id = l.nextInt();
            l.nextLine();
            boolean encontrado = false;
            for (emprestimo emp : empe) {
            if (emp.id == id) {
            System.out.println("CPF: ");
            emp.cad = l.nextInt();
            encontrado = true;
            System.out.println("ATUALIZADO!");
            break;
    }
}
            if (!encontrado) {
            System.out.println("NÃO ENCONTRADO.");
}
            break;
            }
            }
            break;
        }
        }
        }while(opcao !=0);

    }
}

