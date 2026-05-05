/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package film.management;

/**
 *
 * @author bused
 */
class BSTnode {
    String key; //film ya da aktor ismi
    Object data; //film veya aktor nesnesi
    BSTnode left;
    BSTnode right;

    public BSTnode(String key , Object data){
        this.key=key;
        this.data=data;
        this.left=null;
        this.right=null;
 }

}
