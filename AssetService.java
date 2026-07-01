package com.asset.service;

import java.util.Date;
import java.util.List;

import com.asset.bean.Asset;
import com.asset.bean.Checkout;
import com.asset.dao.AssetDAO;
import com.asset.dao.CheckoutDAO;
import com.asset.util.ActiveCheckoutExistsException;
import com.asset.util.AssetNotAvailableException;
import com.asset.util.ValidationException;

public class AssetService {

    AssetDAO assetDAO = new AssetDAO();
    CheckoutDAO checkoutDAO = new CheckoutDAO();

    public Asset viewAssetDetails(String assetTag) throws ValidationException {

        if(assetTag==null || assetTag.trim().isEmpty())
            throw new ValidationException();

        return assetDAO.findAsset(assetTag);
    }

    public List<Asset> viewAllAssets() {
        return assetDAO.viewAllAssets();
    }

    public boolean addNewAsset(Asset asset) throws ValidationException {

        if(asset.getAssetTag()==null || asset.getAssetTag().trim().isEmpty())
            throw new ValidationException();

        if(assetDAO.findAsset(asset.getAssetTag())!=null)
            return false;

        asset.setStatus("ACTIVE");

        return assetDAO.insertAsset(asset);
    }

    public boolean removeAsset(String assetTag)
            throws ValidationException, ActiveCheckoutExistsException {

        if(assetTag==null || assetTag.trim().isEmpty())
            throw new ValidationException();

        if(!checkoutDAO.findActiveCheckoutsByAsset(assetTag).isEmpty())
            throw new ActiveCheckoutExistsException();

        return assetDAO.deleteAsset(assetTag);
    }

    public boolean checkoutAsset(String assetTag,String employeeID,
                                 Date checkoutDate,Date dueDate)
            throws ValidationException, AssetNotAvailableException {

        if(assetTag==null || employeeID==null)
            throw new ValidationException();

        Asset asset = assetDAO.findAsset(assetTag);

        if(asset==null)
            return false;

        if(asset.getAvailableQuantity()==0)
            throw new AssetNotAvailableException();

        Checkout c = new Checkout();

        c.setCheckoutID(checkoutDAO.generateCheckoutID());
        c.setAssetTag(assetTag);
        c.setEmployeeID(employeeID);
        c.setCheckoutDate(checkoutDate);
        c.setDueDate(dueDate);
        c.setStatus("OUT");

        checkoutDAO.recordCheckout(c);

        return assetDAO.updateAssetQuantitiesAndStatus(
                assetTag,
                asset.getAvailableQuantity()-1,
                asset.getStatus());
    }

    public boolean returnAsset(int checkoutID,Date returnDate)
            throws ValidationException {

        Checkout c = checkoutDAO.findCheckoutByID(checkoutID);

        if(c==null)
            return false;

        Asset a = assetDAO.findAsset(c.getAssetTag());

        checkoutDAO.updateCheckoutStatusAndReturnDate(
                checkoutID,
                "RETURNED",
                returnDate);

        return assetDAO.updateAssetQuantitiesAndStatus(
                a.getAssetTag(),
                a.getAvailableQuantity()+1,
                a.getStatus());
    }

    public boolean markAssetLostOrDamaged(int checkoutID,
                                          String status,
                                          Date reportDate)
            throws ValidationException {

        Checkout c = checkoutDAO.findCheckoutByID(checkoutID);

        if(c==null)
            return false;

        Asset a = assetDAO.findAsset(c.getAssetTag());

        checkoutDAO.updateCheckoutStatusAndReturnDate(
                checkoutID,
                status,
                reportDate);

        return assetDAO.updateAssetQuantitiesAndStatus(
                a.getAssetTag(),
                a.getAvailableQuantity(),
                a.getStatus());
    }
}