package com.alura.literalura.model;

public enum Idioma {
    PORTUGUES("pt"),
    INGLES("en"),
    ESPANHOL("es"),
    FRANCES("fr"),
    DESCONHECIDO("unknown");

    private String categoria;

    Idioma(String categoria) {
        this.categoria = categoria;
    }

    public static Idioma fromString(String text) {
        for (Idioma idioma : Idioma.values()) {
            if (idioma.categoria.equalsIgnoreCase(text)) {
                return idioma;
            }
        }
        return Idioma.DESCONHECIDO; // Para evitar erros se vier um idioma novo (ex: chinês)
    }
}