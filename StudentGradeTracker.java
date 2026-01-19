package com.profound;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class StudentGradeTracker extends JFrame implements ActionListener
{
    JLabel l1,l2,l3,l4,l5;
    JTextField t1,t2,t3,t4,t5;
    JButton bAdd, bShowAll,bReport;
    JTable table;
    DefaultTableModel model;
    
    ArrayList<Student> students = new ArrayList<>();
    JProgressBar progressBar;
    
    public StudentGradeTracker()
    {
    	    setTitle("Student Grade Tracker");
    	    setSize(600,400);
    	    setLayout(null);
    	    setLocation(300,150);
    	    setDefaultCloseOperation(EXIT_ON_CLOSE);
    	    l1 = new JLabel("Student Name"); 
    	    l1.setBounds(20, 20, 120, 30); 
    	    add(l1);
    	    
            l2 = new JLabel("C Marks");   
            l2.setBounds(20, 60, 120, 30);
            add(l2);
            
            l3 = new JLabel("CPP Marks");  
            l3.setBounds(20, 100, 120, 30); 
            add(l3);
            
            l4 = new JLabel("HTML Marks");
            l4.setBounds(20, 140, 120, 30);
            add(l4);
            
            l5 = new JLabel("Java Marks");  
            l5.setBounds(20, 180, 120, 30);
            add(l5);

            // TextFields
            t1 = new JTextField();
            t1.setBounds(150, 20, 100, 30);
            add(t1);
            
            t2 = new JTextField(); 
            t2.setBounds(150, 60, 100, 30); 
            add(t2);
            
            t3 = new JTextField();
            t3.setBounds(150, 100, 100, 30);
            add(t3);
            
            t4 = new JTextField(); 
            t4.setBounds(150, 140, 100, 30);
            add(t4);
            
            t5 = new JTextField();
            t5.setBounds(150, 180, 100, 30);
            add(t5);
            
            bAdd = new JButton("Add Student");
            bAdd.setBounds(20, 230, 120, 30); 
            add(bAdd); 
            bAdd.addActionListener(this);
            
            bShowAll = new JButton("Show All"); 
            bShowAll.setBounds(150, 230, 100, 30); 
            add(bShowAll); 
            bShowAll.addActionListener(this);
            
            bReport = new JButton("Progress Report");
            bReport.setBounds(20, 270, 230, 30);
            add(bReport);
            bReport.addActionListener(this);
            
            // Table to show all students
            model = new DefaultTableModel();
            model.addColumn("Name");
            model.addColumn("C");
            model.addColumn("CPP");
            model.addColumn("HTML");
            model.addColumn("Java");
            model.addColumn("GPA");
            model.addColumn("Grade");
            
            table = new JTable(model);
            JScrollPane scroll = new JScrollPane(table);
            scroll.setBounds(270, 20, 350, 250);
            add(scroll);
            
            progressBar = new JProgressBar(0,100);
            progressBar.setBounds(270, 290, 350, 30);
            progressBar.setStringPainted(true);
            add(progressBar);

            setVisible(true);

      
    }

    public void actionPerformed(ActionEvent e)
    {
    	try
    	{
    	        if(e.getSource() == bAdd)
    	        {
    	        	    String name = t1.getText();
    	    	        int c = Integer.parseInt(t2.getText());
    	    	        int cpp = Integer.parseInt(t3.getText());
    	    	        int html = Integer.parseInt(t4.getText());
    	    	        int java = Integer.parseInt(t5.getText());

    	    	        
    	    	        Student s = new Student(name, c, cpp, html, java);

    	            // Student add 
    	            students.add(s);
    	            JOptionPane.showMessageDialog(this, "Student Added Successfully");

    	            t1.setText("");
    	            t2.setText("");
    	            t3.setText("");
    	            t4.setText("");
    	            t5.setText("");
    	        }
    	        else if(e.getSource() == bShowAll)
    	        {
    	            // Table clear
    	            model.setRowCount(0);

    	            // सर्व students table मध्ये दाखवतो
    	            for(Student st : students)
    	            {
    	                model.addRow(new Object[]{
    	                    st.getName(),
    	                    st.getC(),
    	                    st.getCpp(),
    	                    st.getHtml(),
    	                    st.getJava(),
    	                    st.getGpa(),
    	                    st.getGrade()
    	                });
    	            }
    	        }
    	        else if(e.getSource() == bReport) {

                    if(students.isEmpty()) {
                        JOptionPane.showMessageDialog(this,"No student data available");
                        return;
                    }

                    // Last added student report
                    Student st = students.get(students.size()-1);

                    int avg = (st.getC()+st.getCpp()+st.getHtml()+st.getJava())/4;

                    // Progress report popup
 JOptionPane.showMessageDialog(this,"Name:"+st.getName()+"\nGPA:"+st.getGpa()+"\nGrade:"+st.getGrade()+"\nPerformance:"+(avg>=60 ?"Good":"Needs Improvement"));

                    // Chart update
                    progressBar.setValue(avg);
                    progressBar.setString("Overall Performance : " + avg + "%");
                }
    	}
    	catch(Exception ex)
    	{
    		 JOptionPane.showMessageDialog(this, "Please enter valid marks");
    	}
    }

    public static void main(String[] args)
    {
        new StudentGradeTracker();
    }
}
