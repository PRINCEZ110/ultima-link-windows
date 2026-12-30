package com.yscoco.kanha.data;

import com.yscoco.kanha.constant.protocol.UiAction;
import com.yscoco.kanha.constant.protocol.UiFunction;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class UiInfo {
    private UiFunction caseLongClickFunction;
    private UiFunction caseOneClickFunction;
    private UiFunction caseThreeClickFunction;
    private UiFunction caseTwoClickFunction;
    private UiFunction leftLongClickFunction;
    private UiFunction leftOneClickFunction;
    private UiFunction leftThreeClickFunction;
    private UiFunction leftTwoClickFunction;
    private UiFunction rightLongClickFunction;
    private UiFunction rightOneClickFunction;
    private UiFunction rightThreeClickFunction;
    private UiFunction rightTwoClickFunction;
    private List<UiAction> uiActionList;
    private List<UiFunction> uiFunctionList;

    public UiFunction getCaseLongClickFunction() {
        return this.caseLongClickFunction;
    }

    public UiFunction getCaseOneClickFunction() {
        return this.caseOneClickFunction;
    }

    public UiFunction getCaseThreeClickFunction() {
        return this.caseThreeClickFunction;
    }

    public UiFunction getCaseTwoClickFunction() {
        return this.caseTwoClickFunction;
    }

    public UiFunction getLeftLongClickFunction() {
        return this.leftLongClickFunction;
    }

    public UiFunction getLeftOneClickFunction() {
        return this.leftOneClickFunction;
    }

    public UiFunction getLeftThreeClickFunction() {
        return this.leftThreeClickFunction;
    }

    public UiFunction getLeftTwoClickFunction() {
        return this.leftTwoClickFunction;
    }

    public UiFunction getRightLongClickFunction() {
        return this.rightLongClickFunction;
    }

    public UiFunction getRightOneClickFunction() {
        return this.rightOneClickFunction;
    }

    public UiFunction getRightThreeClickFunction() {
        return this.rightThreeClickFunction;
    }

    public UiFunction getRightTwoClickFunction() {
        return this.rightTwoClickFunction;
    }

    public List<UiAction> getUiActionList() {
        return this.uiActionList;
    }

    public List<UiFunction> getUiFunctionList() {
        return this.uiFunctionList;
    }

    public void setCaseLongClickFunction(UiFunction uiFunction) {
        this.caseLongClickFunction = uiFunction;
    }

    public void setCaseOneClickFunction(UiFunction uiFunction) {
        this.caseOneClickFunction = uiFunction;
    }

    public void setCaseThreeClickFunction(UiFunction uiFunction) {
        this.caseThreeClickFunction = uiFunction;
    }

    public void setCaseTwoClickFunction(UiFunction uiFunction) {
        this.caseTwoClickFunction = uiFunction;
    }

    public void setLeftLongClickFunction(UiFunction uiFunction) {
        this.leftLongClickFunction = uiFunction;
    }

    public void setLeftOneClickFunction(UiFunction uiFunction) {
        this.leftOneClickFunction = uiFunction;
    }

    public void setLeftThreeClickFunction(UiFunction uiFunction) {
        this.leftThreeClickFunction = uiFunction;
    }

    public void setLeftTwoClickFunction(UiFunction uiFunction) {
        this.leftTwoClickFunction = uiFunction;
    }

    public void setRightLongClickFunction(UiFunction uiFunction) {
        this.rightLongClickFunction = uiFunction;
    }

    public void setRightOneClickFunction(UiFunction uiFunction) {
        this.rightOneClickFunction = uiFunction;
    }

    public void setRightThreeClickFunction(UiFunction uiFunction) {
        this.rightThreeClickFunction = uiFunction;
    }

    public void setRightTwoClickFunction(UiFunction uiFunction) {
        this.rightTwoClickFunction = uiFunction;
    }

    public void setUiActionList(List<UiAction> list) {
        this.uiActionList = list;
    }

    public void setUiFunctionList(List<UiFunction> list) {
        this.uiFunctionList = list;
    }

    public String toString() {
        return "UiInfo{leftOneClickAction=" + this.leftOneClickFunction + ", leftTwoClickAction=" + this.leftTwoClickFunction + ", leftThreeClickAction=" + this.leftThreeClickFunction + ", leftLongClickAction=" + this.leftLongClickFunction + ", rightOneClickAction=" + this.rightOneClickFunction + ", rightTwoClickAction=" + this.rightTwoClickFunction + ", rightThreeClickAction=" + this.rightThreeClickFunction + ", rightLongClickAction=" + this.rightLongClickFunction + ", caseOneClickAction=" + this.caseOneClickFunction + ", caseTwoClickAction=" + this.caseTwoClickFunction + ", caseThreeClickAction=" + this.caseThreeClickFunction + ", caseLongClickAction=" + this.caseLongClickFunction + '}';
    }
}
