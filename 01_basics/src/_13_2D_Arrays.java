public class _13_2D_Arrays {

    public static void main(String []args){
        // 2D array // matrix
        // used to store data of some students(rows) marks in some subjects(columns)
        // 4*3 =12 space/size reserved in memory allocatiion
        int marks[][] = new int[4][3]; // [rows][columns]
        //[1st studetnt][mark in 1st subj say hindi]
        marks [0][0] =  80; // index both starts from 0 either in rows/columns
        marks[0][1]=44;

//        System.out.println(marks[0][0]);
//        System.out.println(marks[0][1]);
//        System.out.println(marks[0][2]); // by defualt pre defined value 0
//        System.out.println(marks[0][4]); // array index out of bound exception

        // better way to declaration and intiliztion of values as
        int marksBetter [][] = {
                {80,44,56}, // 1st student marks(row) in respc. 3 columns(subjects)
                {40,34,33}

        };
        System.out.println(marksBetter[0][0]);
//        System.out.println(marksBetter[0][3]); // arrayindexoutofbound exception
//        System.out.println(marksBetter[2][0]); //arrayindexoutofbound exception

    }
}
