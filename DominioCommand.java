name: Compilar plugin

on:
  push:
    branches: [ main, master ]
  workflow_dispatch: {}

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - name: Descargar codigo
        uses: actions/checkout@v4

      - name: Instalar JDK 21
        uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: '25'
          cache: maven

      - name: Compilar con Maven
        run: mvn -B clean package

      - name: Subir el .jar como artefacto descargable
        uses: actions/upload-artifact@v4
        with:
          name: dominio-expansion-jar
          path: target/*.jar
