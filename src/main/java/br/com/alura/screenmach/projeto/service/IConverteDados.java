package br.com.alura.screenmach.projeto.service;

public interface IConverteDados {
    <T> T oterDados(String json, Class<T> classe);
}
