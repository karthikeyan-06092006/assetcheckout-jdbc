package com.asset.app; 
 
import java.util.Date; 
import java.util.Scanner; 
 
import com.asset.bean.Asset; 
import com.asset.service.AssetService; 
import com.asset.util.ActiveCheckoutExistsException; 
import com.asset.util.AssetNotAvailableException; 
import com.asset.util.ValidationException; 
 
public class AssetMain { 
 
    private static AssetService assetService; 
 
    public static void main(String[] args) { 
 
        assetService = new AssetService(); 
        Scanner sc = new Scanner(System.in); 
 
        System.out.println("--- IT Asset Checkout & Return Console ---"); 
 
        try { 
 
            Asset a = new Asset(); 
            a.setAssetTag("HEADSET-360"); 
            a.setCategory("HEADSET"); 
            a.setModel("Boult buds 360"); 
            a.setSerialNo("Boult"); 
            a.setTotalQuantity(20); 
            a.setAvailableQuantity(20); 
            a.setStatus("ACTIVE"); 
 
            boolean r = assetService.addNewAsset(a); 
 
            System.out.println(r ? "ASSET ADDED" : "ASSET ADD FAILED"); 
 
        } catch (ValidationException e) { 
 
            System.out.println("Validation Error: " + e); 
 
        } catch (Exception e) { 
 
            System.out.println("System Error: " + e.getMessage()); 
        } 
 
        try { 
 
            boolean r = assetService.checkoutAsset( 
                    "HEADSET-360", 
                    "EMP2007", 
                    new Date(), 
                    new Date()); 
 
            System.out.println(r ? "CHECKOUT SUCCESS" : "CHECKOUT FAILED"); 
 
        } catch (AssetNotAvailableException e) { 
 
            System.out.println("Availability Error: " + e); 
 
        } catch (ValidationException e) { 
 
            System.out.println("Validation Error: " + e); 
 
        } catch (Exception e) { 
 
            System.out.println("System Error: " + e.getMessage()); 
        } 
 
        try { 
        	assetService.returnAsset(910021, new Date());
            boolean r = assetService.removeAsset("HEADSET-360"); 
 
            System.out.println(r ? "ASSET REMOVED" : "ASSET REMOVAL FAILED"); 
 
        } catch (ActiveCheckoutExistsException e) { 
 
            System.out.println("Removal Blocked: " + e); 
 
        } catch (ValidationException e) { 
 
            System.out.println("Validation Error: " + e); 	
 
        } catch (Exception e) { 
 
            System.out.println("System Error: " + e.getMessage()); 
        } 
 
        sc.close(); 
    } 
} 