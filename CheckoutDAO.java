package com.asset.dao; 
 
import java.sql.*; 
import java.util.ArrayList; 
import java.util.Date; 
import java.util.List; 
 
import com.asset.bean.Checkout; 
import com.asset.util.DBUtil; 
 
public class CheckoutDAO { 
 
    public int generateCheckoutID() { 
 
        int id = 910001; 
 
        try { 
 
            Connection con = DBUtil.getDBConnection(); 
 
            String sql = "SELECT NVL(MAX(CHECKOUT_ID),910000)+1 FROM CHECKOUT_TBL"; 
 
            PreparedStatement ps = con.prepareStatement(sql); 
 
            ResultSet rs = ps.executeQuery(); 
 
            if (rs.next()) { 
                id = rs.getInt(1); 
            } 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
 
        return id; 
    } 
 
    public boolean recordCheckout(Checkout checkout) { 
 
        try { 
 
            Connection con = DBUtil.getDBConnection(); 
 
            String sql = "INSERT INTO CHECKOUT_TBL VALUES(?,?,?,?,?,?,?)"; 
 
            PreparedStatement ps = con.prepareStatement(sql); 
 
            ps.setInt(1, checkout.getCheckoutID()); 
            ps.setString(2, checkout.getAssetTag()); 
            ps.setString(3, checkout.getEmployeeID()); 
            ps.setDate(4, new java.sql.Date(checkout.getCheckoutDate().getTime())); 
            ps.setDate(5, new java.sql.Date(checkout.getDueDate().getTime())); 
            ps.setDate(6, null); 
            ps.setString(7, checkout.getStatus()); 
 
            return ps.executeUpdate() > 0; 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
 
        return false; 
    } 
 
    public boolean updateCheckoutStatusAndReturnDate(int checkoutID, 
                                                     String status, 
                                                     Date returnDate) { 
 
        try { 
 
            Connection con = DBUtil.getDBConnection(); 
 
            String sql = "UPDATE CHECKOUT_TBL SET STATUS=?, RETURN_DATE=? WHERE CHECKOUT_ID=?"; 
 
            PreparedStatement ps = con.prepareStatement(sql); 
 
            ps.setString(1, status); 
            ps.setDate(2, new java.sql.Date(returnDate.getTime())); 
            ps.setInt(3, checkoutID); 
 
            return ps.executeUpdate() > 0; 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
 
        return false; 
    } 
 
    public List<Checkout> findActiveCheckoutsByAsset(String assetTag) { 
 
        List<Checkout> list = new ArrayList<>(); 
 
        try { 
 
            Connection con = DBUtil.getDBConnection(); 
 
            String sql = "SELECT * FROM CHECKOUT_TBL WHERE ASSET_TAG=? AND STATUS IN ('OUT','LOST','DAMAGED')"; 
 
            PreparedStatement ps = con.prepareStatement(sql); 
 
            ps.setString(1, assetTag); 
 
            ResultSet rs = ps.executeQuery(); 
 
            while (rs.next()) { 
 
                Checkout c = new Checkout(); 
 
                c.setCheckoutID(rs.getInt("CHECKOUT_ID")); 
                c.setAssetTag(rs.getString("ASSET_TAG")); 
                c.setEmployeeID(rs.getString("EMPLOYEE_ID")); 
                c.setCheckoutDate(rs.getDate("CHECKOUT_DATE")); 
                c.setDueDate(rs.getDate("DUE_DATE")); 
                c.setReturnDate(rs.getDate("RETURN_DATE")); 
                c.setStatus(rs.getString("STATUS")); 
 
                list.add(c); 
            } 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
 
        return list; 
    } 
 
    public Checkout findCheckoutByID(int checkoutID) { 
 
        Checkout checkout = null; 
 
        try { 
 
            Connection con = DBUtil.getDBConnection(); 
 
            String sql = "SELECT * FROM CHECKOUT_TBL WHERE CHECKOUT_ID=?"; 
 
            PreparedStatement ps = con.prepareStatement(sql); 
 
            ps.setInt(1, checkoutID); 
 
            ResultSet rs = ps.executeQuery(); 
 
            if (rs.next()) { 
 
                checkout = new Checkout(); 
 
                checkout.setCheckoutID(rs.getInt("CHECKOUT_ID")); 
                checkout.setAssetTag(rs.getString("ASSET_TAG")); 
                checkout.setEmployeeID(rs.getString("EMPLOYEE_ID")); 
                checkout.setCheckoutDate(rs.getDate("CHECKOUT_DATE")); 
                checkout.setDueDate(rs.getDate("DUE_DATE")); 
                checkout.setReturnDate(rs.getDate("RETURN_DATE")); 
                checkout.setStatus(rs.getString("STATUS")); 
            } 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
 
        return checkout; 
    } 
}