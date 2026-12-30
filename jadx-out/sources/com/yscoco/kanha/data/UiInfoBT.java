package com.yscoco.kanha.data;

import com.yscoco.kanha.constant.protocol.UiActionBT;
import com.yscoco.kanha.constant.protocol.UiFunctionBT;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class UiInfoBT {
    private UiFunctionBT caseLongClickFunction;
    private UiFunctionBT caseOneClickFunction;
    private UiFunctionBT caseThreeClickFunction;
    private UiFunctionBT caseTwoClickFunction;
    private UiFunctionBT leftLongClickFunction;
    private UiFunctionBT leftOneClickFunction;
    private UiFunctionBT leftThreeClickFunction;
    private UiFunctionBT leftTwoClickFunction;
    private UiFunctionBT rightLongClickFunction;
    private UiFunctionBT rightOneClickFunction;
    private UiFunctionBT rightThreeClickFunction;
    private UiFunctionBT rightTwoClickFunction;
    private List<UiActionBT> uiActionList;
    private List<UiFunctionBT> uiFunctionList;

    public UiFunctionBT getCaseLongClickFunction() {
        return this.caseLongClickFunction;
    }

    public UiFunctionBT getCaseOneClickFunction() {
        return this.caseOneClickFunction;
    }

    public UiFunctionBT getCaseThreeClickFunction() {
        return this.caseThreeClickFunction;
    }

    public UiFunctionBT getCaseTwoClickFunction() {
        return this.caseTwoClickFunction;
    }

    public UiFunctionBT getLeftLongClickFunction() {
        return this.leftLongClickFunction;
    }

    public UiFunctionBT getLeftOneClickFunction() {
        return this.leftOneClickFunction;
    }

    public UiFunctionBT getLeftThreeClickFunction() {
        return this.leftThreeClickFunction;
    }

    public UiFunctionBT getLeftTwoClickFunction() {
        return this.leftTwoClickFunction;
    }

    public UiFunctionBT getRightLongClickFunction() {
        return this.rightLongClickFunction;
    }

    public UiFunctionBT getRightOneClickFunction() {
        return this.rightOneClickFunction;
    }

    public UiFunctionBT getRightThreeClickFunction() {
        return this.rightThreeClickFunction;
    }

    public UiFunctionBT getRightTwoClickFunction() {
        return this.rightTwoClickFunction;
    }

    public List<UiActionBT> getUiActionList() {
        return this.uiActionList;
    }

    public List<UiFunctionBT> getUiFunctionBTList() {
        return this.uiFunctionList;
    }

    public void setCaseLongClickFunction(UiFunctionBT uiFunctionBT) {
        this.caseLongClickFunction = uiFunctionBT;
    }

    public void setCaseOneClickFunction(UiFunctionBT uiFunctionBT) {
        this.caseOneClickFunction = uiFunctionBT;
    }

    public void setCaseThreeClickFunction(UiFunctionBT uiFunctionBT) {
        this.caseThreeClickFunction = uiFunctionBT;
    }

    public void setCaseTwoClickFunction(UiFunctionBT uiFunctionBT) {
        this.caseTwoClickFunction = uiFunctionBT;
    }

    public void setLeftLongClickFunction(UiFunctionBT uiFunctionBT) {
        this.leftLongClickFunction = uiFunctionBT;
    }

    public void setLeftOneClickFunction(UiFunctionBT uiFunctionBT) {
        this.leftOneClickFunction = uiFunctionBT;
    }

    public void setLeftThreeClickFunction(UiFunctionBT uiFunctionBT) {
        this.leftThreeClickFunction = uiFunctionBT;
    }

    public void setLeftTwoClickFunction(UiFunctionBT uiFunctionBT) {
        this.leftTwoClickFunction = uiFunctionBT;
    }

    public void setRightLongClickFunction(UiFunctionBT uiFunctionBT) {
        this.rightLongClickFunction = uiFunctionBT;
    }

    public void setRightOneClickFunction(UiFunctionBT uiFunctionBT) {
        this.rightOneClickFunction = uiFunctionBT;
    }

    public void setRightThreeClickFunction(UiFunctionBT uiFunctionBT) {
        this.rightThreeClickFunction = uiFunctionBT;
    }

    public void setRightTwoClickFunction(UiFunctionBT uiFunctionBT) {
        this.rightTwoClickFunction = uiFunctionBT;
    }

    public void setUiActionList(List<UiActionBT> list) {
        this.uiActionList = list;
    }

    public void setUiFunctionList(List<UiFunctionBT> list) {
        this.uiFunctionList = list;
    }

    public String toString() {
        return "UiInfoBT{leftOneClickAction=" + this.leftOneClickFunction + ", leftTwoClickAction=" + this.leftTwoClickFunction + ", leftThreeClickAction=" + this.leftThreeClickFunction + ", leftLongClickAction=" + this.leftLongClickFunction + ", rightOneClickAction=" + this.rightOneClickFunction + ", rightTwoClickAction=" + this.rightTwoClickFunction + ", rightThreeClickAction=" + this.rightThreeClickFunction + ", rightLongClickAction=" + this.rightLongClickFunction + ", caseOneClickAction=" + this.caseOneClickFunction + ", caseTwoClickAction=" + this.caseTwoClickFunction + ", caseThreeClickAction=" + this.caseThreeClickFunction + ", caseLongClickAction=" + this.caseLongClickFunction + '}';
    }
}
