package com.index;

public class LinkedList_SearchElement {
	static class Node{
		int data;
		Node next;
		
		Node(int data){
			this.data = data;
			this.next = null;
		}
	}
	
	static Node head;
	
	static void insertAtEnd(int data) {
		Node newNode = new Node(data);
		
		if(head==null)
		{
			head = newNode;
			return;
		}
		
		Node temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		temp.next = newNode;
	}
	static boolean search(int key) {
		Node temp = head;
		while(temp!=null) {
			if(temp.data==key) {
				return true;
			}
			temp = temp.next;
		}
		return false;
	}
	static void printList() {
		Node temp = head;
		while(temp!=null) {
			System.out.print(temp.data+" ");
			temp = temp.next;
		}
		System.out.println();
	}
	

	public static void main(String[] args) {
		insertAtEnd(10);
		insertAtEnd(20);
		insertAtEnd(30);
		insertAtEnd(40);
		
		printList();
		
		int key = 30;
		
		if(search(key)) {
			System.out.println(key + " found in the linked list");
		}else {
			System.out.println(key + " Not found in the linked list");
		}
		
	}

}
