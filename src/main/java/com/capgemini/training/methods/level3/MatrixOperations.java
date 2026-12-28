package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.Arrays;

// Java Methods Level 3: MatrixOperations
public class MatrixOperations {
    static double[][] randomMatrix(int rows,int columns){double[][] matrix=new double[rows][columns];for(int i=0;i<rows;i++)for(int j=0;j<columns;j++)matrix[i][j]=(int)(Math.random()*10);return matrix;}
    static double[][] add(double[][] a,double[][] b){double[][] result=new double[a.length][a[0].length];for(int i=0;i<a.length;i++)for(int j=0;j<a[0].length;j++)result[i][j]=a[i][j]+b[i][j];return result;}
    static double[][] subtract(double[][] a,double[][] b){double[][] result=new double[a.length][a[0].length];for(int i=0;i<a.length;i++)for(int j=0;j<a[0].length;j++)result[i][j]=a[i][j]-b[i][j];return result;}
    static double[][] multiply(double[][] a,double[][] b){double[][] result=new double[a.length][b[0].length];for(int i=0;i<a.length;i++)for(int j=0;j<b[0].length;j++)for(int k=0;k<b.length;k++)result[i][j]+=a[i][k]*b[k][j];return result;}
    static double[][] transpose(double[][] a){double[][] result=new double[a[0].length][a.length];for(int i=0;i<a.length;i++)for(int j=0;j<a[0].length;j++)result[j][i]=a[i][j];return result;}
    static double determinant2(double[][] a){return a[0][0]*a[1][1]-a[0][1]*a[1][0];}
    static double[][] minor(double[][] a,int row,int column){double[][] result=new double[2][2];int r=0;for(int i=0;i<3;i++){if(i==row)continue;int c=0;for(int j=0;j<3;j++)if(j!=column)result[r][c++]=a[i][j];r++;}return result;}
    static double determinant3(double[][] a){double result=0;for(int j=0;j<3;j++)result+=(j%2==0?1:-1)*a[0][j]*determinant2(minor(a,0,j));return result;}
    static double[][] inverse2(double[][] a){double det=determinant2(a);if(det==0)return new double[0][0];return new double[][]{{a[1][1]/det,-a[0][1]/det},{-a[1][0]/det,a[0][0]/det}};}
    static double[][] inverse3(double[][] a){double det=determinant3(a);if(det==0)return new double[0][0];double[][] result=new double[3][3];for(int i=0;i<3;i++)for(int j=0;j<3;j++)result[j][i]=((i+j)%2==0?1:-1)*determinant2(minor(a,i,j))/det;return result;}
    static void display(String label,double[][] matrix){System.out.println(label);if(matrix.length==0)System.out.println("No inverse");for(double[] row:matrix)System.out.println(Arrays.toString(row));}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        for(int size=2;size<=3;size++){double[][] a=randomMatrix(size,size),b=randomMatrix(size,size);display("A",a);display("B",b);display("Addition",add(a,b));display("Subtraction",subtract(a,b));display("Multiplication",multiply(a,b));display("Transpose",transpose(a));System.out.println("Determinant: "+(size==2?determinant2(a):determinant3(a)));display("Inverse",size==2?inverse2(a):inverse3(a));}
        }
    }
}
