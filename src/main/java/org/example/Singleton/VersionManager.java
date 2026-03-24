package org.example.Singleton;

public class VersionManager {

    private static final VersionManager instance = new VersionManager();

    //Inicia na versão 1.0.0
    //Dados guardados na classe
    //A versão é um dado calculado

    private int major = 1;
    private int minor = 0;
    private int patch = 0;

    private VersionManager(){}

        public static VersionManager getInstance(){
            return instance;
        }

    public void incrementMajor(){
        this.major ++;
        this.minor = 0;
        this.patch = 0;
    }

    public void incrementMinor(){
        this.minor++;
        this.patch = 0;

    }

    public void incrementPatch(){
        this.patch ++;
    }

    public String getActualVersion() {
        return toString();
    }

    public String toString() {
        return major + "." + minor + "." + patch;
    }

    public void setVersion(int major, int minor, int patch){
        this.major = major;
        this.minor = minor;
        this.patch = patch;
    }
    //Para testes e para quando quero em algum momento fazer uma correção fora do protocolo
}
