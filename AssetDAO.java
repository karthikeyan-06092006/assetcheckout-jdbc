package com.asset.dao; 
 
import java.sql.*; 
import java.util.ArrayList; 
import java.util.List; 
 
import com.asset.bean.Asset; 
import com.asset.util.DBUtil; 
 
public class AssetDAO { 
 
    public Asset findAsset(String assetTag) { 
        Asset asset = null; 
 
        try { 
            Connection con = DBUtil.getDBConnection(); 
 
            String sql = "SELECT * FROM ASSET_TBL WHERE ASSET_TAG = ?"; 
            PreparedStatement ps = con.prepareStatement(sql); 
            ps.setString(1, assetTag); 
 
            ResultSet rs = ps.executeQuery(); 
 
            if (rs.next()) { 
                asset = new Asset(); 
                asset.setAssetTag(rs.getString("ASSET_TAG")); 
                asset.setCategory(rs.getString("CATEGORY")); 
                asset.setModel(rs.getString("MODEL")); 
                asset.setSerialNo(rs.getString("SERIAL_NO")); 
                asset.setTotalQuantity(rs.getInt("TOTAL_QUANTITY")); 
                asset.setAvailableQuantity(rs.getInt("AVAILABLE_QUANTITY")); 
                asset.setStatus(rs.getString("STATUS")); 
            } 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
 
        return asset; 
    } 
 
    public List<Asset> viewAllAssets() { 
 
        List<Asset> list = new ArrayList<>(); 
 
        try { 
            Connection con = DBUtil.getDBConnection(); 
 
            String sql = "SELECT * FROM ASSET_TBL"; 
            PreparedStatement ps = con.prepareStatement(sql); 
 
            ResultSet rs = ps.executeQuery(); 
 
            while (rs.next()) { 
 
                Asset asset = new Asset(); 
 
                asset.setAssetTag(rs.getString("ASSET_TAG")); 
                asset.setCategory(rs.getString("CATEGORY")); 
                asset.setModel(rs.getString("MODEL")); 
                asset.setSerialNo(rs.getString("SERIAL_NO")); 
                asset.setTotalQuantity(rs.getInt("TOTAL_QUANTITY")); 
                asset.setAvailableQuantity(rs.getInt("AVAILABLE_QUANTITY")); 
                asset.setStatus(rs.getString("STATUS")); 
 
                list.add(asset); 
            } 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
 
        return list; 
    } 
 
    public boolean insertAsset(Asset asset) { 
 
        try { 
 
            Connection con = DBUtil.getDBConnection(); 
 
            String sql = "INSERT INTO ASSET_TBL VALUES(?,?,?,?,?,?,?)"; 
 
            PreparedStatement ps = con.prepareStatement(sql); 
 
            ps.setString(1, asset.getAssetTag()); 
            ps.setString(2, asset.getCategory()); 
            ps.setString(3, asset.getModel()); 
            ps.setString(4, asset.getSerialNo()); 
            ps.setInt(5, asset.getTotalQuantity()); 
            ps.setInt(6, asset.getAvailableQuantity()); 
            ps.setString(7, asset.getStatus()); 
 
            return ps.executeUpdate() > 0; 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
 
        return false; 
    } 
 
    public boolean updateAssetQuantitiesAndStatus(String assetTag, 
                                                  int newAvailableQuantity, 
                                                  String newStatus) { 
 
        try { 
 
            Connection con = DBUtil.getDBConnection(); 
 
            String sql = "UPDATE ASSET_TBL SET AVAILABLE_QUANTITY=?, STATUS=? WHERE ASSET_TAG=?"; 
 
            PreparedStatement ps = con.prepareStatement(sql); 
 
            ps.setInt(1, newAvailableQuantity); 
            ps.setString(2, newStatus); 
            ps.setString(3, assetTag); 
 
            return ps.executeUpdate() > 0; 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
 
        return false; 
    } 
 
    public boolean deleteAsset(String assetTag) { 
 
        try { 
 
            Connection con = DBUtil.getDBConnection(); 
 
            String sql = "DELETE FROM ASSET_TBL WHERE ASSET_TAG=?"; 
 
            PreparedStatement ps = con.prepareStatement(sql); 
 
            ps.setString(1, assetTag); 
 
            return ps.executeUpdate() > 0; 
 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
 
        return false; 
    } 
} 