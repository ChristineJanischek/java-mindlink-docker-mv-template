package klassen;


import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridLayout;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.Color;
import javax.swing.border.LineBorder;

import javax.swing.JButton;
import javax.swing.ImageIcon;

public class MainWindow extends JFrame
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args)
	{
		EventQueue.invokeLater(new Runnable()
		{
			public void run()
			{
				try
				{
					MainWindow frame = new MainWindow();
					frame.setVisible(true);
				}
				catch (Exception e)
				{
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MainWindow()
	{
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 419, 681);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(9, 6, 1, 1));
		
		JPanel appTitle_layout = new JPanel();
		appTitle_layout.setBackground(Color.WHITE);
		contentPane.add(appTitle_layout);
		appTitle_layout.setLayout(new GridLayout(0, 1, 1, 1));
		
		JLabel appTitle_lb1 = new JLabel("MindLink");
		appTitle_lb1.setIcon(new ImageIcon(MainWindow.class.getResource("/images/logo_final.png")));
		appTitle_lb1.setHorizontalAlignment(SwingConstants.CENTER);
		appTitle_lb1.setFont(new Font("Verdana", Font.PLAIN, 23));
		appTitle_layout.add(appTitle_lb1);
		
		JPanel buttonList_layout = new JPanel();
		buttonList_layout.setBackground(Color.WHITE);
		contentPane.add(buttonList_layout);
		buttonList_layout.setLayout(new GridLayout(0, 2, 5, 5));
		
		JButton appButton_bt1 = new JButton("Start game!");
		buttonList_layout.add(appButton_bt1);
		
		JButton appButton_bt2 = new JButton("Manage own tasks!");
		buttonList_layout.add(appButton_bt2);
		
		JPanel TaskListTitle_layout = new JPanel();
		TaskListTitle_layout.setBackground(Color.WHITE);
		contentPane.add(TaskListTitle_layout);
		TaskListTitle_layout.setLayout(new GridLayout(0, 1, 1, 1));
		
		JLabel taskListTitle_lb1 = new JLabel("Task list:");
		taskListTitle_lb1.setBackground(Color.WHITE);
		taskListTitle_lb1.setVerticalAlignment(SwingConstants.BOTTOM);
		taskListTitle_lb1.setHorizontalAlignment(SwingConstants.LEFT);
		taskListTitle_lb1.setFont(new Font("Verdana", Font.PLAIN, 11));
		TaskListTitle_layout.add(taskListTitle_lb1);
		
		JPanel taskList_layout = new JPanel();
		taskList_layout.setBackground(Color.WHITE);
		contentPane.add(taskList_layout);
		taskList_layout.setLayout(new GridLayout(2, 6, 5, 5));
		
		JPanel taskPanelFor_lb1 = new JPanel();
		taskPanelFor_lb1.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		taskList_layout.add(taskPanelFor_lb1);
		
		JLabel task_lb1 = new JLabel("task 1");
		task_lb1.setHorizontalAlignment(SwingConstants.CENTER);
		task_lb1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		taskPanelFor_lb1.add(task_lb1);
		
		JPanel taskPanelFor_lb2 = new JPanel();
		taskPanelFor_lb2.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		taskList_layout.add(taskPanelFor_lb2);
		
		JLabel task_lb2 = new JLabel("task 2");
		task_lb2.setHorizontalAlignment(SwingConstants.CENTER);
		task_lb2.setFont(new Font("Tahoma", Font.PLAIN, 15));
		taskPanelFor_lb2.add(task_lb2);
		
		JPanel taskPanelFor_lb3 = new JPanel();
		taskPanelFor_lb3.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		taskList_layout.add(taskPanelFor_lb3);
		
		JLabel task_lb3 = new JLabel("task 3");
		task_lb3.setHorizontalAlignment(SwingConstants.CENTER);
		task_lb3.setFont(new Font("Tahoma", Font.PLAIN, 15));
		taskPanelFor_lb3.add(task_lb3);
		
		JPanel taskPanelFor_lb4 = new JPanel();
		taskPanelFor_lb4.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		taskList_layout.add(taskPanelFor_lb4);
		
		JLabel task_lb4 = new JLabel("task 4");
		task_lb4.setHorizontalAlignment(SwingConstants.CENTER);
		task_lb4.setFont(new Font("Tahoma", Font.PLAIN, 15));
		taskPanelFor_lb4.add(task_lb4);
		
		JPanel taskPanelFor_lb5 = new JPanel();
		taskPanelFor_lb5.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		taskList_layout.add(taskPanelFor_lb5);
		
		JLabel task_lb5 = new JLabel("task 5");
		task_lb5.setHorizontalAlignment(SwingConstants.CENTER);
		task_lb5.setFont(new Font("Tahoma", Font.PLAIN, 15));
		taskPanelFor_lb5.add(task_lb5);
		
		JPanel taskPanelFor_lb6 = new JPanel();
		taskPanelFor_lb6.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		taskList_layout.add(taskPanelFor_lb6);
		
		JLabel task_lb6 = new JLabel("task 6");
		task_lb6.setHorizontalAlignment(SwingConstants.CENTER);
		task_lb6.setFont(new Font("Tahoma", Font.PLAIN, 15));
		taskPanelFor_lb6.add(task_lb6);
		
		JPanel taskPanelFor_lb7 = new JPanel();
		taskPanelFor_lb7.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		taskList_layout.add(taskPanelFor_lb7);
		
		JLabel task_lb7 = new JLabel("task 7");
		task_lb7.setHorizontalAlignment(SwingConstants.CENTER);
		task_lb7.setFont(new Font("Tahoma", Font.PLAIN, 15));
		taskPanelFor_lb7.add(task_lb7);
		
		JPanel taskPanelFor_lb8 = new JPanel();
		taskPanelFor_lb8.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		taskList_layout.add(taskPanelFor_lb8);
		
		JLabel task_lb8 = new JLabel("task 8");
		task_lb8.setHorizontalAlignment(SwingConstants.CENTER);
		task_lb8.setFont(new Font("Tahoma", Font.PLAIN, 15));
		taskPanelFor_lb8.add(task_lb8);
		
		JPanel taskPanelFor_lb9 = new JPanel();
		taskPanelFor_lb9.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		taskList_layout.add(taskPanelFor_lb9);
		
		JLabel task_lb9 = new JLabel("task 9");
		task_lb9.setHorizontalAlignment(SwingConstants.CENTER);
		task_lb9.setFont(new Font("Tahoma", Font.PLAIN, 15));
		taskPanelFor_lb9.add(task_lb9);
		
		JPanel taskPanelFor_lb10 = new JPanel();
		taskPanelFor_lb10.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		taskList_layout.add(taskPanelFor_lb10);
		
		JLabel task_lb10 = new JLabel("task 10");
		task_lb10.setHorizontalAlignment(SwingConstants.CENTER);
		task_lb10.setFont(new Font("Tahoma", Font.PLAIN, 15));
		taskPanelFor_lb10.add(task_lb10);
		
		JPanel taskPanelFor_lb11 = new JPanel();
		taskPanelFor_lb11.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		taskList_layout.add(taskPanelFor_lb11);
		
		JLabel task_lb11 = new JLabel("task 11");
		task_lb11.setHorizontalAlignment(SwingConstants.CENTER);
		task_lb11.setFont(new Font("Tahoma", Font.PLAIN, 15));
		taskPanelFor_lb11.add(task_lb11);
		
		JPanel taskPanelFor_lb12 = new JPanel();
		taskPanelFor_lb12.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		taskList_layout.add(taskPanelFor_lb12);
		
		JLabel task_lb12 = new JLabel("task 12");
		task_lb12.setHorizontalAlignment(SwingConstants.CENTER);
		task_lb12.setFont(new Font("Tahoma", Font.PLAIN, 15));
		taskPanelFor_lb12.add(task_lb12);
		
		JPanel resultListTitle_layout = new JPanel();
		resultListTitle_layout.setBackground(Color.WHITE);
		contentPane.add(resultListTitle_layout);
		resultListTitle_layout.setLayout(new GridLayout(0, 1, 1, 1));
		
		JLabel resultListTitle_lb1 = new JLabel("Results:");
		resultListTitle_lb1.setBackground(Color.WHITE);
		resultListTitle_lb1.setVerticalAlignment(SwingConstants.BOTTOM);
		resultListTitle_lb1.setHorizontalAlignment(SwingConstants.LEFT);
		resultListTitle_lb1.setFont(new Font("Verdana", Font.PLAIN, 10));
		resultListTitle_layout.add(resultListTitle_lb1);
		
		JPanel resultList_layout = new JPanel();
		contentPane.add(resultList_layout);
		resultList_layout.setLayout(new GridLayout(2, 6, 5, 5));
		
		JPanel resultPanelFor_lb1 = new JPanel();
		resultPanelFor_lb1.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		resultList_layout.add(resultPanelFor_lb1);
		
		JLabel result_lb1 = new JLabel("1");
		result_lb1.setHorizontalAlignment(SwingConstants.CENTER);
		result_lb1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		resultPanelFor_lb1.add(result_lb1);
		
		JPanel resultPanelFor_lb2 = new JPanel();
		resultPanelFor_lb2.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		resultList_layout.add(resultPanelFor_lb2);
		
		JLabel result_lb2 = new JLabel("2");
		result_lb2.setHorizontalAlignment(SwingConstants.CENTER);
		result_lb2.setFont(new Font("Tahoma", Font.PLAIN, 15));
		resultPanelFor_lb2.add(result_lb2);
		
		JPanel resultPanelFor_lb3 = new JPanel();
		resultPanelFor_lb3.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		resultList_layout.add(resultPanelFor_lb3);
		
		JLabel result_lb3 = new JLabel("3");
		result_lb3.setHorizontalAlignment(SwingConstants.CENTER);
		result_lb3.setFont(new Font("Tahoma", Font.PLAIN, 15));
		resultPanelFor_lb3.add(result_lb3);
		
		JPanel resultPanelFor_lb4 = new JPanel();
		resultPanelFor_lb4.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		resultList_layout.add(resultPanelFor_lb4);
		
		JLabel result_lb4 = new JLabel("4");
		result_lb4.setHorizontalAlignment(SwingConstants.CENTER);
		result_lb4.setFont(new Font("Tahoma", Font.PLAIN, 15));
		resultPanelFor_lb4.add(result_lb4);
		
		JPanel resultPanelFor_lb5 = new JPanel();
		resultPanelFor_lb5.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		resultList_layout.add(resultPanelFor_lb5);
		
		JLabel result_lb5 = new JLabel("5");
		result_lb5.setHorizontalAlignment(SwingConstants.CENTER);
		result_lb5.setFont(new Font("Tahoma", Font.PLAIN, 15));
		resultPanelFor_lb5.add(result_lb5);
		
		JPanel resultPanelFor_lb6 = new JPanel();
		resultPanelFor_lb6.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		resultList_layout.add(resultPanelFor_lb6);
		
		JLabel result_lb6 = new JLabel("6");
		result_lb6.setHorizontalAlignment(SwingConstants.CENTER);
		result_lb6.setFont(new Font("Tahoma", Font.PLAIN, 15));
		resultPanelFor_lb6.add(result_lb6);
		
		JPanel resultPanelFor_lb7 = new JPanel();
		resultPanelFor_lb7.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		resultList_layout.add(resultPanelFor_lb7);
		
		JLabel result_lb7 = new JLabel("7");
		result_lb7.setHorizontalAlignment(SwingConstants.CENTER);
		result_lb7.setFont(new Font("Tahoma", Font.PLAIN, 15));
		resultPanelFor_lb7.add(result_lb7);
		
		JPanel resultPanelFor_lb8 = new JPanel();
		resultPanelFor_lb8.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		resultList_layout.add(resultPanelFor_lb8);
		
		JLabel result_lb8 = new JLabel("8");
		result_lb8.setHorizontalAlignment(SwingConstants.CENTER);
		result_lb8.setFont(new Font("Tahoma", Font.PLAIN, 15));
		resultPanelFor_lb8.add(result_lb8);
		
		JPanel resultPanelFor_lb9 = new JPanel();
		resultPanelFor_lb9.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		resultList_layout.add(resultPanelFor_lb9);
		
		JLabel result_lb9 = new JLabel("9");
		result_lb9.setHorizontalAlignment(SwingConstants.CENTER);
		result_lb9.setFont(new Font("Tahoma", Font.PLAIN, 15));
		resultPanelFor_lb9.add(result_lb9);
		
		JPanel resultPanelFor_lb10 = new JPanel();
		resultPanelFor_lb10.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		resultList_layout.add(resultPanelFor_lb10);
		
		JLabel result_lb10 = new JLabel("10");
		result_lb10.setHorizontalAlignment(SwingConstants.CENTER);
		result_lb10.setFont(new Font("Tahoma", Font.PLAIN, 15));
		resultPanelFor_lb10.add(result_lb10);
		
		JPanel resultPanelFor_lb11 = new JPanel();
		resultPanelFor_lb11.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		resultList_layout.add(resultPanelFor_lb11);
		
		JLabel result_lb11 = new JLabel("11");
		result_lb11.setHorizontalAlignment(SwingConstants.CENTER);
		result_lb11.setFont(new Font("Tahoma", Font.PLAIN, 15));
		resultPanelFor_lb11.add(result_lb11);
		
		JPanel resultPanelFor_lb12 = new JPanel();
		resultPanelFor_lb12.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		resultList_layout.add(resultPanelFor_lb12);
		
		JLabel result_lb12 = new JLabel("12");
		result_lb12.setHorizontalAlignment(SwingConstants.CENTER);
		result_lb12.setFont(new Font("Tahoma", Font.PLAIN, 15));
		resultPanelFor_lb12.add(result_lb12);
		
		JPanel dragcardTitle_layout = new JPanel();
		dragcardTitle_layout.setBackground(Color.WHITE);
		contentPane.add(dragcardTitle_layout);
		dragcardTitle_layout.setLayout(new GridLayout(0, 1, 1, 1));
		
		JLabel lbDragcardlist = new JLabel("Dragable cards:");
		lbDragcardlist.setBackground(Color.WHITE);
		lbDragcardlist.setVerticalAlignment(SwingConstants.BOTTOM);
		lbDragcardlist.setHorizontalAlignment(SwingConstants.LEFT);
		lbDragcardlist.setFont(new Font("Verdana", Font.PLAIN, 10));
		dragcardTitle_layout.add(lbDragcardlist);
		
		JPanel dragableList_layout = new JPanel();
		contentPane.add(dragableList_layout);
		dragableList_layout.setLayout(new GridLayout(2, 6, 5, 5));
		
		JPanel dragPanelFor_lb1 = new JPanel();
		dragableList_layout.add(dragPanelFor_lb1);
		dragPanelFor_lb1.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		
		JLabel drag_lb1 = new JLabel("1");
		dragPanelFor_lb1.add(drag_lb1);
		drag_lb1.setHorizontalAlignment(SwingConstants.CENTER);
		drag_lb1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		
		JPanel dragPanelFor_lb2 = new JPanel();
		dragableList_layout.add(dragPanelFor_lb2);
		dragPanelFor_lb2.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		
		JLabel drag_lb2 = new JLabel("2");
		dragPanelFor_lb2.add(drag_lb2);
		drag_lb2.setHorizontalAlignment(SwingConstants.CENTER);
		drag_lb2.setFont(new Font("Tahoma", Font.PLAIN, 15));
		
		JPanel dragPanelFor_lb3 = new JPanel();
		dragableList_layout.add(dragPanelFor_lb3);
		dragPanelFor_lb3.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		
		JLabel drag_lb3 = new JLabel("3");
		dragPanelFor_lb3.add(drag_lb3);
		drag_lb3.setHorizontalAlignment(SwingConstants.CENTER);
		drag_lb3.setFont(new Font("Tahoma", Font.PLAIN, 15));
		
		JPanel dragPanelFor_lb4 = new JPanel();
		dragableList_layout.add(dragPanelFor_lb4);
		dragPanelFor_lb4.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		
		JLabel drag_lb4 = new JLabel("4");
		dragPanelFor_lb4.add(drag_lb4);
		drag_lb4.setHorizontalAlignment(SwingConstants.CENTER);
		drag_lb4.setFont(new Font("Tahoma", Font.PLAIN, 15));
		
		JPanel dragPanelFor_lb5 = new JPanel();
		dragableList_layout.add(dragPanelFor_lb5);
		dragPanelFor_lb5.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		
		JLabel drag_lb5 = new JLabel("5");
		dragPanelFor_lb5.add(drag_lb5);
		drag_lb5.setHorizontalAlignment(SwingConstants.CENTER);
		drag_lb5.setFont(new Font("Tahoma", Font.PLAIN, 15));
		
		JPanel dragPanelFor_lb6 = new JPanel();
		dragableList_layout.add(dragPanelFor_lb6);
		dragPanelFor_lb6.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		
		JLabel drag_lb6 = new JLabel("6");
		dragPanelFor_lb6.add(drag_lb6);
		drag_lb6.setHorizontalAlignment(SwingConstants.CENTER);
		drag_lb6.setFont(new Font("Tahoma", Font.PLAIN, 15));
		
		JPanel dragPanelFor_lb7 = new JPanel();
		dragableList_layout.add(dragPanelFor_lb7);
		dragPanelFor_lb7.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		
		JLabel drag_lb7 = new JLabel("7");
		dragPanelFor_lb7.add(drag_lb7);
		drag_lb7.setHorizontalAlignment(SwingConstants.CENTER);
		drag_lb7.setFont(new Font("Tahoma", Font.PLAIN, 15));
		
		JPanel dragPanelFor_lb8 = new JPanel();
		dragableList_layout.add(dragPanelFor_lb8);
		dragPanelFor_lb8.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		
		JLabel drag_lb8 = new JLabel("8");
		dragPanelFor_lb8.add(drag_lb8);
		drag_lb8.setHorizontalAlignment(SwingConstants.CENTER);
		drag_lb8.setFont(new Font("Tahoma", Font.PLAIN, 15));
		
		JPanel dragPanelFor_lb9 = new JPanel();
		dragableList_layout.add(dragPanelFor_lb9);
		dragPanelFor_lb9.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		
		JLabel drag_lb9 = new JLabel("9");
		dragPanelFor_lb9.add(drag_lb9);
		drag_lb9.setHorizontalAlignment(SwingConstants.CENTER);
		drag_lb9.setFont(new Font("Tahoma", Font.PLAIN, 15));
		
		JPanel dragPanelFor_lb10 = new JPanel();
		dragableList_layout.add(dragPanelFor_lb10);
		dragPanelFor_lb10.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		
		JLabel drag_lb10 = new JLabel("10");
		dragPanelFor_lb10.add(drag_lb10);
		drag_lb10.setHorizontalAlignment(SwingConstants.CENTER);
		drag_lb10.setFont(new Font("Tahoma", Font.PLAIN, 15));
		
		JPanel dragPanelFor_lb11 = new JPanel();
		dragableList_layout.add(dragPanelFor_lb11);
		dragPanelFor_lb11.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		
		JLabel drag_lb11 = new JLabel("11");
		dragPanelFor_lb11.add(drag_lb11);
		drag_lb11.setHorizontalAlignment(SwingConstants.CENTER);
		drag_lb11.setFont(new Font("Tahoma", Font.PLAIN, 15));
		
		JPanel dragPanelFor_lb12 = new JPanel();
		dragableList_layout.add(dragPanelFor_lb12);
		dragPanelFor_lb12.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		
		JLabel drag_lb12 = new JLabel("12");
		drag_lb12.setHorizontalAlignment(SwingConstants.CENTER);
		drag_lb12.setFont(new Font("Tahoma", Font.PLAIN, 15));
		dragPanelFor_lb12.add(drag_lb12);
	}

}
