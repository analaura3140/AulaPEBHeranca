package heranca;

public class PessoaPrincipal {

	public static void main(String[] args) {

		Pessoa pessoa = new Pessoa("Luna", "(15) 990000-0000");
		System.out.println("Pessoa: ");
		System.out.println("Nome: " + pessoa.getNome());
		System.out.println("Telefone: " + pessoa.getTelefone());

		System.out.println("");
		
		PessoaFisica pessoaFisica = new PessoaFisica("Cacau", "(15) 990000-0001", "123.456.789-00", "300.456.989-X");
		System.out.println("Pessoa Fisica: ");
		System.out.println("Nome: " + pessoaFisica.getNome());
		System.out.println("Telefone: " + pessoaFisica.getTelefone());
		System.out.println("cpf: " + pessoaFisica.getCpf());
		System.out.println("Rg: " + pessoaFisica.getRg());

		System.out.println("");
		
		PessoaJuridica pessoaJuridica = new PessoaJuridica("Luna", "(15) 990000-0002", "12.345.678/9001-23");
		System.out.println("Pessoa Juridica: ");
		System.out.println("Nome: " + pessoaJuridica.getNome());
		System.out.println("Telefone: " + pessoaJuridica.getTelefone());
		System.out.println("cpf: " + pessoaJuridica.getCnpj());
	}

}
