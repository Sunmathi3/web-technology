<%@ page import="java.sql.*" %>
<%@ page import="com.bloodbank.dao.DBConnection" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View Blood Stock - BloodCare</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: "Segoe UI", Arial, sans-serif;
        }

        body {
            background: #a8cfe3;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 30px;
        }

        .outer-box {
            width: 100%;
            max-width: 1100px;
            background: #a8cfe3;
            border-radius: 30px;
            padding: 26px;
        }

        .main-box {
            background: #dfeef7;
            border-radius: 10px;
            padding: 35px;
            position: relative;
            overflow: hidden;
            box-shadow: 0 10px 24px rgba(0, 0, 0, 0.08);
        }

        .main-box::before {
            content: "";
            position: absolute;
            width: 500px;
            height: 500px;
            background: rgba(255, 255, 255, 0.55);
            border-radius: 50%;
            top: -100px;
            left: -120px;
        }

        .content {
            position: relative;
            z-index: 2;
        }

        .top-bar {
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 15px;
            margin-bottom: 30px;
        }

        .title {
            color: #c71f32;
            font-size: 34px;
            font-weight: 800;
            letter-spacing: 1px;
        }

        .home-link {
            text-decoration: none;
            background: #acd4eb;
            color: white;
            padding: 10px 18px;
            border-radius: 10px;
            font-size: 14px;
            font-weight: 600;
            transition: 0.3s;
        }

        .home-link:hover {
            background: #95c8e4;
        }

        .subtitle {
            color: #6f7d86;
            font-size: 16px;
            margin-bottom: 25px;
            max-width: 700px;
            line-height: 1.6;
        }

        .table-card {
            background: rgba(255, 255, 255, 0.72);
            border-radius: 18px;
            padding: 30px;
            box-shadow: 0 6px 18px rgba(0, 0, 0, 0.06);
            overflow-x: auto;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background: #ffffff;
            border-radius: 14px;
            overflow: hidden;
        }

        th {
            background: #c71f32;
            color: white;
            text-align: left;
            padding: 14px 16px;
            font-size: 15px;
            font-weight: 700;
        }

        td {
            padding: 14px 16px;
            border-bottom: 1px solid #e6edf2;
            color: #4f5f6a;
            font-size: 15px;
            text-align: center;
        }

        tr:hover td {
            background: #f7fbfe;
        }

        .empty-row {
            text-align: center;
            font-weight: 600;
            color: #6f7d86;
        }

        .error-row {
            text-align: center;
            font-weight: 600;
            color: #c71f32;
        }

        .action-row {
            margin-top: 28px;
            display: flex;
            gap: 14px;
            flex-wrap: wrap;
        }

        .btn {
            border: none;
            cursor: pointer;
            text-decoration: none;
            padding: 13px 24px;
            border-radius: 12px;
            font-size: 15px;
            font-weight: 700;
            transition: 0.3s;
            display: inline-block;
        }

        .btn-primary {
            background: #c71f32;
            color: white;
        }

        .btn-primary:hover {
            background: #af1a2b;
        }

        .btn-secondary {
            background: #acd4eb;
            color: white;
        }

        .btn-secondary:hover {
            background: #95c8e4;
        }
    </style>
</head>
<body>
    <div class="outer-box">
        <div class="main-box">
            <div class="content">
                <div class="top-bar">
                    <div class="title">VIEW BLOOD STOCK</div>
                    <a href="index.html" class="home-link">Back to Home</a>
                </div>

                <p class="subtitle">
                    Check the currently available blood stock details in the BloodCare Management System.
                </p>

                <div class="table-card">
                    <table>
                        <tr>
                            <th>Blood Group</th>
                            <th>Units Available</th>
                        </tr>

                        <%
                        Connection con = null;
                        Statement st = null;
                        ResultSet rs = null;
                        boolean hasData = false;

                        try {
                            con = DBConnection.getConnection();
                            st = con.createStatement();
                            rs = st.executeQuery("SELECT * FROM BloodStock");

                            while(rs.next()){
                                hasData = true;
                        %>
                        <tr>
                            <td><%= rs.getString("blood_group") %></td>
                            <td><%= rs.getInt("units") %></td>
                        </tr>
                        <%
                            }

                            if(!hasData){
                        %>
                        <tr>
                            <td colspan="2" class="empty-row">No blood stock available</td>
                        </tr>
                        <%
                            }

                        } catch(Exception e){
                        %>
                        <tr>
                            <td colspan="2" class="error-row">Error: <%= e.getMessage() %></td>
                        </tr>
                        <%
                            e.printStackTrace();
                        } finally {
                            try { if(rs != null) rs.close(); } catch(Exception e) {}
                            try { if(st != null) st.close(); } catch(Exception e) {}
                            try { if(con != null) con.close(); } catch(Exception e) {}
                        }
                        %>
                    </table>
                </div>

                <div class="action-row">
                    <a href="index.html" class="btn btn-primary">Go to Home</a>
                    <a href="view_stock.jsp" class="btn btn-secondary">Refresh</a>
                </div>
            </div>
        </div>
    </div>
</body>
</html>