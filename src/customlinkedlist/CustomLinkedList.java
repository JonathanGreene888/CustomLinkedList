package customlinkedlist;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import node.Node;

public class CustomLinkedList<T> implements Iterable<T> {
    private Node<T> head;

    //initializing
    public CustomLinkedList() {
        this.head = null;
    }
    
	// insert node
    public void insert(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode; 
        } else {
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            // set current node to new node
            current.next = newNode; 
        }
    }
	
	// delete node
    public void delete(T data) {
        if (head == null) {
        	// if no node found return
            return; 
        }

        if (head.data.equals(data)) {
            head = head.next;
            return;
        }

        Node<T> current = head;
        Node<T> previous = null;
        while (current != null && !current.data.equals(data)) {
            previous = current;
            current = current.next;
        }

        if (current != null) {
            previous.next = current.next;
        }
    }
	
    	// iterator
    	public Iterator<T> iterator() {
            return new LinkedListIterator();
        }
        
        // Inner class implementing the Iterator interface
        private class LinkedListIterator implements Iterator<T> {
            private Node<T> current;

            public LinkedListIterator() {
                this.current = head;
            }

            @Override
            public boolean hasNext() {
                return current != null; 
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T data = current.data; 
                current = current.next;
                return data;
            }
        }
       
		@SuppressWarnings("unchecked")
		public void readFromFile(String name) throws IOException {
            try (BufferedReader reader = new BufferedReader(new FileReader(name))) {
            
                // represents the line you are reading
                String line;
                while ((line = reader.readLine()) != null) {
                   
                    String lineWithoutWhiteSpace = line.trim();
                    if (!lineWithoutWhiteSpace.isEmpty()) {
                        try {
                            Integer value = Integer.parseInt(lineWithoutWhiteSpace);
                            this.insert((T) value);
                        } catch (NumberFormatException e) {
                            System.err.println("Skipping line without integers: " + lineWithoutWhiteSpace);
                        }
                    }
                }
            }
        }
        
        public static void main(String[] args) {
            CustomLinkedList<String> customList = new CustomLinkedList<>();

            // Insert elements
            customList.insert("Crossbow");
            customList.insert("Sword");
            customList.insert("Shield");

            System.out.println("List after insertion:");
            for (String item : customList) {
                System.out.println(item);
            }

            // Delete
            customList.delete("Sword");

            System.out.println("List after removing sword:");
            for (String item : customList) {
                System.out.println(item);
            }

            // Delete something that doesn't exist
            customList.delete("Staff");

            System.out.println("List after trying to delete the Staff:");
            for (String item : customList) {
                System.out.println(item);
            }

            // Insert another element
            customList.insert("Long Sword");

            System.out.println("List after inserting the Long Sword:");
            Iterator<String> iterator = customList.iterator();
            while (iterator.hasNext()) {
                System.out.println(iterator.next());
            }
            
            // read from file and show linked list
            CustomLinkedList<Integer> integerList = new CustomLinkedList<>();
            
            try {
//                integerList.readFromFile("integers.txt"); cant get to work 
            	integerList.readFromFile("C:\\Users\\jonat\\eclipse-workspace\\CustomLinkedList\\src\\integers.txt");
                System.out.println("List after reading from file:");
                for (Integer item : integerList) {
                    System.out.println(item);
                }
            } catch (IOException e) {
                System.err.println("Error reading file: " + e.getMessage());
            }
        }
}