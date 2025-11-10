package com.ams.utils;

import com.ams.models.User;
import com.ams.models.Attendance;
import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class XMLHandler {
    private static final String DATA_PATH = System.getProperty("catalina.base") + "/webapps/AMS/data/";
    private static final String USERS_XML = DATA_PATH + "users.xml";
    private static final String ATTENDANCE_XML = DATA_PATH + "attendance.xml";
    private static final String CLASSES_XML = DATA_PATH + "classes.xml";
    
    private DocumentBuilderFactory factory;
    private DocumentBuilder builder;
    private TransformerFactory transformerFactory;
    
    public XMLHandler() {
        try {
            factory = DocumentBuilderFactory.newInstance();
            builder = factory.newDocumentBuilder();
            transformerFactory = TransformerFactory.newInstance();
            initializeDataFiles();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void initializeDataFiles() {
        File dataDir = new File(DATA_PATH);
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }
        
        if (!new File(USERS_XML).exists()) {
            createDefaultUsersFile();
        }
        if (!new File(ATTENDANCE_XML).exists()) {
            createDefaultAttendanceFile();
        }
        if (!new File(CLASSES_XML).exists()) {
            createDefaultClassesFile();
        }
    }
    
    private void createDefaultUsersFile() {
        try {
            Document doc = builder.newDocument();
            Element root = doc.createElement("users");
            doc.appendChild(root);
            
            // Add default admin
            Element admin = doc.createElement("user");
            admin.setAttribute("id", "U001");
            admin.setAttribute("role", "ADMIN");
            
            Element username = doc.createElement("username");
            username.setTextContent("admin");
            admin.appendChild(username);
            
            Element password = doc.createElement("password");
            password.setTextContent("admin123");
            admin.appendChild(password);
            
            Element name = doc.createElement("name");
            name.setTextContent("System Administrator");
            admin.appendChild(name);
            
            Element email = doc.createElement("email");
            email.setTextContent("admin@ams.com");
            admin.appendChild(email);
            
            root.appendChild(admin);
            
            // Add default teacher
            Element teacher = doc.createElement("user");
            teacher.setAttribute("id", "T001");
            teacher.setAttribute("role", "TEACHER");
            
            username = doc.createElement("username");
            username.setTextContent("teacher1");
            teacher.appendChild(username);
            
            password = doc.createElement("password");
            password.setTextContent("teacher123");
            teacher.appendChild(password);
            
            name = doc.createElement("name");
            name.setTextContent("Dr. John Smith");
            teacher.appendChild(name);
            
            email = doc.createElement("email");
            email.setTextContent("john.smith@ams.com");
            teacher.appendChild(email);
            
            root.appendChild(teacher);
            
            // Add default student
            Element student = doc.createElement("user");
            student.setAttribute("id", "S001");
            student.setAttribute("role", "STUDENT");
            
            username = doc.createElement("username");
            username.setTextContent("student1");
            student.appendChild(username);
            
            password = doc.createElement("password");
            password.setTextContent("student123");
            student.appendChild(password);
            
            name = doc.createElement("name");
            name.setTextContent("Ravi Kumar");
            student.appendChild(name);
            
            email = doc.createElement("email");
            email.setTextContent("ravi.kumar@ams.com");
            student.appendChild(email);
            
            root.appendChild(student);
            
            saveDocument(doc, USERS_XML);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void createDefaultAttendanceFile() {
        try {
            Document doc = builder.newDocument();
            Element root = doc.createElement("attendance");
            doc.appendChild(root);
            saveDocument(doc, ATTENDANCE_XML);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void createDefaultClassesFile() {
        try {
            Document doc = builder.newDocument();
            Element root = doc.createElement("classes");
            doc.appendChild(root);
            
            // Add default class
            Element classElem = doc.createElement("class");
            classElem.setAttribute("id", "CSE-101");
            
            Element className = doc.createElement("name");
            className.setTextContent("Computer Science Engineering - Year 1");
            classElem.appendChild(className);
            
            Element subjects = doc.createElement("subjects");
            
            Element subject1 = doc.createElement("subject");
            subject1.setTextContent("Java Programming");
            subjects.appendChild(subject1);
            
            Element subject2 = doc.createElement("subject");
            subject2.setTextContent("Data Structures");
            subjects.appendChild(subject2);
            
            Element subject3 = doc.createElement("subject");
            subject3.setTextContent("Database Management");
            subjects.appendChild(subject3);
            
            classElem.appendChild(subjects);
            
            Element students = doc.createElement("students");
            Element studentRef = doc.createElement("student");
            studentRef.setAttribute("id", "S001");
            students.appendChild(studentRef);
            classElem.appendChild(students);
            
            root.appendChild(classElem);
            
            saveDocument(doc, CLASSES_XML);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void saveDocument(Document doc, String filePath) throws Exception {
        Transformer transformer = transformerFactory.newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(new File(filePath));
        transformer.transform(source, result);
    }
    
    public User authenticateUser(String username, String password) {
        try {
            Document doc = builder.parse(new File(USERS_XML));
            NodeList userList = doc.getElementsByTagName("user");
            
            for (int i = 0; i < userList.getLength(); i++) {
                Element userElem = (Element) userList.item(i);
                String uname = userElem.getElementsByTagName("username").item(0).getTextContent();
                String pwd = userElem.getElementsByTagName("password").item(0).getTextContent();
                
                if (uname.equals(username) && pwd.equals(password)) {
                    User user = new User();
                    user.setUserId(userElem.getAttribute("id"));
                    user.setUsername(uname);
                    user.setRole(userElem.getAttribute("role"));
                    user.setName(userElem.getElementsByTagName("name").item(0).getTextContent());
                    user.setEmail(userElem.getElementsByTagName("email").item(0).getTextContent());
                    return user;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        try {
            Document doc = builder.parse(new File(USERS_XML));
            NodeList userList = doc.getElementsByTagName("user");
            
            for (int i = 0; i < userList.getLength(); i++) {
                Element userElem = (Element) userList.item(i);
                User user = new User();
                user.setUserId(userElem.getAttribute("id"));
                user.setUsername(userElem.getElementsByTagName("username").item(0).getTextContent());
                user.setRole(userElem.getAttribute("role"));
                user.setName(userElem.getElementsByTagName("name").item(0).getTextContent());
                user.setEmail(userElem.getElementsByTagName("email").item(0).getTextContent());
                users.add(user);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return users;
    }
    
    public boolean addUser(User user) {
        try {
            Document doc = builder.parse(new File(USERS_XML));
            Element root = doc.getDocumentElement();
            
            Element userElem = doc.createElement("user");
            userElem.setAttribute("id", user.getUserId());
            userElem.setAttribute("role", user.getRole());
            
            Element username = doc.createElement("username");
            username.setTextContent(user.getUsername());
            userElem.appendChild(username);
            
            Element password = doc.createElement("password");
            password.setTextContent(user.getPassword());
            userElem.appendChild(password);
            
            Element name = doc.createElement("name");
            name.setTextContent(user.getName());
            userElem.appendChild(name);
            
            Element email = doc.createElement("email");
            email.setTextContent(user.getEmail());
            userElem.appendChild(email);
            
            root.appendChild(userElem);
            saveDocument(doc, USERS_XML);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean markAttendance(Attendance attendance) {
        try {
            Document doc = builder.parse(new File(ATTENDANCE_XML));
            Element root = doc.getDocumentElement();
            
            Element attendanceElem = doc.createElement("record");
            attendanceElem.setAttribute("id", attendance.getAttendanceId());
            
            Element studentId = doc.createElement("studentId");
            studentId.setTextContent(attendance.getStudentId());
            attendanceElem.appendChild(studentId);
            
            Element classId = doc.createElement("classId");
            classId.setTextContent(attendance.getClassId());
            attendanceElem.appendChild(classId);
            
            Element subject = doc.createElement("subject");
            subject.setTextContent(attendance.getSubjectName());
            attendanceElem.appendChild(subject);
            
            Element date = doc.createElement("date");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            date.setTextContent(sdf.format(attendance.getDate()));
            attendanceElem.appendChild(date);
            
            Element status = doc.createElement("status");
            status.setTextContent(attendance.getStatus());
            attendanceElem.appendChild(status);
            
            Element markedBy = doc.createElement("markedBy");
            markedBy.setTextContent(attendance.getMarkedBy());
            attendanceElem.appendChild(markedBy);
            
            root.appendChild(attendanceElem);
            saveDocument(doc, ATTENDANCE_XML);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Attendance> getAttendanceByStudent(String studentId) {
        List<Attendance> attendanceList = new ArrayList<>();
        try {
            Document doc = builder.parse(new File(ATTENDANCE_XML));
            NodeList records = doc.getElementsByTagName("record");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            
            for (int i = 0; i < records.getLength(); i++) {
                Element record = (Element) records.item(i);
                String sid = record.getElementsByTagName("studentId").item(0).getTextContent();
                
                if (sid.equals(studentId)) {
                    Attendance attendance = new Attendance();
                    attendance.setAttendanceId(record.getAttribute("id"));
                    attendance.setStudentId(sid);
                    attendance.setClassId(record.getElementsByTagName("classId").item(0).getTextContent());
                    attendance.setSubjectName(record.getElementsByTagName("subject").item(0).getTextContent());
                    attendance.setDate(sdf.parse(record.getElementsByTagName("date").item(0).getTextContent()));
                    attendance.setStatus(record.getElementsByTagName("status").item(0).getTextContent());
                    attendance.setMarkedBy(record.getElementsByTagName("markedBy").item(0).getTextContent());
                    attendanceList.add(attendance);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return attendanceList;
    }
    
    public Map<String, Object> calculateAttendancePercentage(String studentId) {
        Map<String, Object> result = new HashMap<>();
        List<Attendance> records = getAttendanceByStudent(studentId);
        
        Map<String, Integer> totalClasses = new HashMap<>();
        Map<String, Integer> attendedClasses = new HashMap<>();
        
        for (Attendance att : records) {
            String subject = att.getSubjectName();
            totalClasses.put(subject, totalClasses.getOrDefault(subject, 0) + 1);
            if ("PRESENT".equals(att.getStatus())) {
                attendedClasses.put(subject, attendedClasses.getOrDefault(subject, 0) + 1);
            }
        }
        
        Map<String, Double> percentages = new HashMap<>();
        int overallTotal = 0;
        int overallAttended = 0;
        
        for (String subject : totalClasses.keySet()) {
            int total = totalClasses.get(subject);
            int attended = attendedClasses.getOrDefault(subject, 0);
            double percentage = (attended * 100.0) / total;
            percentages.put(subject, percentage);
            overallTotal += total;
            overallAttended += attended;
        }
        
        double overallPercentage = overallTotal > 0 ? (overallAttended * 100.0) / overallTotal : 0;
        
        result.put("subjectWise", percentages);
        result.put("overall", overallPercentage);
        result.put("totalClasses", overallTotal);
        result.put("attendedClasses", overallAttended);
        
        return result;
    }
    
    public List<Map<String, String>> getClassesWithSubjects() {
        List<Map<String, String>> classList = new ArrayList<>();
        try {
            Document doc = builder.parse(new File(CLASSES_XML));
            NodeList classes = doc.getElementsByTagName("class");
            
            for (int i = 0; i < classes.getLength(); i++) {
                Element classElem = (Element) classes.item(i);
                Map<String, String> classInfo = new HashMap<>();
                classInfo.put("id", classElem.getAttribute("id"));
                classInfo.put("name", classElem.getElementsByTagName("name").item(0).getTextContent());
                
                NodeList subjects = classElem.getElementsByTagName("subject");
                StringBuilder subjectList = new StringBuilder();
                for (int j = 0; j < subjects.getLength(); j++) {
                    if (j > 0) subjectList.append(", ");
                    subjectList.append(subjects.item(j).getTextContent());
                }
                classInfo.put("subjects", subjectList.toString());
                classList.add(classInfo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return classList;
    }
    
    public List<String> getStudentsByClass(String classId) {
        List<String> students = new ArrayList<>();
        try {
            Document doc = builder.parse(new File(CLASSES_XML));
            NodeList classes = doc.getElementsByTagName("class");
            
            for (int i = 0; i < classes.getLength(); i++) {
                Element classElem = (Element) classes.item(i);
                if (classElem.getAttribute("id").equals(classId)) {
                    NodeList studentNodes = classElem.getElementsByTagName("student");
                    for (int j = 0; j < studentNodes.getLength(); j++) {
                        Element studentElem = (Element) studentNodes.item(j);
                        students.add(studentElem.getAttribute("id"));
                    }
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return students;
    }
}