package org.example

import java.sql.DriverManager

fun main() {
    val url = "jdbc:postgresql://localhost:5432/seubanco"
    val user = "postgres"
    val password = "senha"

    val sqlCreate = """
        CREATE TABLE IF NOT EXISTS Pessoa (
            idPessoa SERIAL PRIMARY KEY,
            nome VARCHAR(100) NOT NULL,
            cpf VARCHAR(14) UNIQUE NOT NULL
        )
    """.trimIndent()

    DriverManager.getConnection(url, user, password).use { conn ->
        conn.createStatement().use { stmt ->
            stmt.execute(sqlCreate)
        }
    }

    // Inserir exemplo de pessoa
    val sqlInsert = "INSERT INTO Pessoa (nome, cpf) VALUES ('Ana Silva', '123.456.789-00')"
    DriverManager.getConnection(url, user, password).use { conn ->
        conn.createStatement().use { stmt ->
            stmt.executeUpdate(sqlInsert)
        }
    }

    // Buscar todas as pessoas que tenham "A" no nome
    val filtro = "A"
    val sqlSelect = "SELECT idPessoa, nome, cpf FROM Pessoa WHERE nome ILIKE '%$filtro%'"

    val pessoas = mutableListOf<Pessoa>()

    DriverManager.getConnection(url, user, password).use { conn ->
        conn.createStatement().use { stmt ->
            val rs = stmt.executeQuery(sqlSelect)
            while (rs.next()) {
                val pessoa = Pessoa(
                    idPessoa = rs.getInt("idPessoa"),
                    nome = rs.getString("nome"),
                    cpf = rs.getString("cpf")
                )
                pessoas.add(pessoa)
            }
        }
    }

    pessoas.forEach { println(it) }
}

//José Luiz Zanella, Ruan Bauer, Augusto iurko, joao vitor bortoluzi, iuri giroldi
