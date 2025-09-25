package schoolStudents;

public class Students {
    public String name;
    private double nota;
    protected String curso;

    public Students(String name, double nota, String curso){
        this.name=name;
        this.nota=nota;
        this.curso=curso;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        if (nota >= 0) {
            this.nota = nota;
        } else {
            System.out.println("la nota debe ser mayor o igual a 0");
            
        }
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void aprovado(){
        if (nota>=3.0) {
            System.out.println("el estudiante "+name+" con una nota de "+nota+" del curso "+curso +" fue aprovado ");

        }else{
            System.out.println("el estudiante "+name+" con una nota de "+nota+" del curso "+curso +" no fue aprovado ");
        }
    }

}
