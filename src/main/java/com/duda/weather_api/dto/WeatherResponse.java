package com.duda.weather_api.dto;

public class WeatherResponse {

    private String cidade;
    private double temperatura;
    private double sensacaoTermica;
    private String descricao;

    public WeatherResponse(String cidade, double temperatura, double sensacaoTermica, String descricao) {
        this.cidade = cidade;
        this.temperatura = temperatura;
        this.sensacaoTermica = sensacaoTermica;
        this.descricao = descricao;
    }

    public String getCidade() {
        return cidade;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public double getSensacaoTermica() {
        return sensacaoTermica;
    }

    public String getDescricao() {
        return descricao;
    }
}