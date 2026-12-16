package com.daaw;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.daaw.vF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class ContainerElement extends VisualElement {
    public List children;

    public ContainerElement() {
        super(2, 1.0f, 1.0f);
        this.children = new ArrayList();
    }

    @Override // com.daaw.VisualElement
    public void bindRenderTarget(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase) {
        super.bindRenderTarget(renderTarget, glFramebufferBase);
        for (VisualElement visualElement : (Iterable<VisualElement>) (Iterable) this.children) {
            if (visualElement.isVisible()) {
                visualElement.bindRenderTarget(renderTarget, glFramebufferBase);
            }
        }
    }

    public abstract VisualElement Y(int i, String str, String str2);

    public void addChild(VisualElement visualElement) {
        AbstractC6278lb.c("addChildAtEnd", null, visualElement.parent);
        this.children.add(visualElement);
        visualElement.parent = this;
    }

    public void a0(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase, ProgressCallback mw) {
        Iterator it = this.children.iterator();
        while (it.hasNext()) {
            ((VisualElement) it.next()).y(renderTarget, glFramebufferBase, mw);
        }
    }

    public boolean b0(PropertyListSource rw, ErrorReporter errorReporter) {
        if (rw == null) {
            return false;
        }
        int size = this.children.size();
        for (int i = 0; i < size; i++) {
            if (!((VisualElement) this.children.get(i)).saveTo((PropertyGroup) rw.b(), 0, errorReporter)) {
                return false;
            }
        }
        return true;
    }

    public VisualElement getChildAt(int i) {
        VisualElement visualElement = (VisualElement) this.children.remove(i);
        visualElement.parent = null;
        return visualElement;
    }

    @Override // com.daaw.VisualElement
    public void release() {
        Iterator it = this.children.iterator();
        while (it.hasNext()) {
            ((VisualElement) it.next()).release();
        }
        super.release();
    }

    public void d0(RenderContext renderContext, GlFramebufferBase glFramebufferBase) {
        for (VisualElement visualElement : (Iterable<VisualElement>) (Iterable) this.children) {
            if (visualElement.isVisible()) {
                visualElement.render(renderContext, glFramebufferBase);
                visualElement.drawSelectionHighlight(renderContext);
            } else {
                visualElement.E(renderContext, glFramebufferBase);
            }
        }
    }

    @Override // com.daaw.VisualElement
    public VisualElement findById(int i) {
        VisualElement visualElementE = super.findById(i);
        if (visualElementE != null) {
            return visualElementE;
        }
        Iterator it = this.children.iterator();
        while (it.hasNext()) {
            VisualElement visualElementE2 = ((VisualElement) it.next()).findById(i);
            if (visualElementE2 != null) {
                return visualElementE2;
            }
        }
        return null;
    }

    public void renderChildren(RenderContext renderContext) {
        for (VisualElement visualElement : (Iterable<VisualElement>) (Iterable) this.children) {
            if (visualElement.isVisible()) {
                visualElement.F(renderContext);
            }
        }
    }

    public boolean f0(PropertyListSource rw) {
        if (rw == null) {
            return false;
        }
        int iC = rw.c();
        int size = 0;
        for (int i = 0; i < iC; i++) {
            PropertyGroup propertyGroup = (PropertyGroup) rw.a(i);
            String strC = propertyGroup.C();
            String strE = propertyGroup.E();
            if (size >= this.children.size()) {
                VisualElement visualElementY = Y(i, strC, strE);
                if (visualElementY != null) {
                    addChild(visualElementY);
                    size = this.children.size() - 1;
                }
            } else if (!ThemeSearchFilter.a((VisualElement) this.children.get(size), strC, strE)) {
                ((VisualElement) this.children.get(size)).release();
                VisualElement visualElementY2 = Y(i, strC, strE);
                if (visualElementY2 != null) {
                    this.children.set(size, visualElementY2);
                }
            }
            ((VisualElement) this.children.get(size)).loadFrom((PropertyGroup) rw.a(i), i);
            size++;
        }
        while (size < this.children.size()) {
            List list = this.children;
            ((VisualElement) list.remove(list.size() - 1)).release();
        }
        return true;
    }

    @Override // com.daaw.VisualElement
    public void invalidateResources() {
        super.invalidateResources();
        Iterator it = this.children.iterator();
        while (it.hasNext()) {
            ((VisualElement) it.next()).invalidateResources();
        }
    }

    @Override // com.daaw.VisualElement
    public void y(RenderTarget renderTarget, GlFramebufferBase glFramebufferBase, ProgressCallback mw) {
        super.y(renderTarget, glFramebufferBase, mw);
        a0(renderTarget, glFramebufferBase, mw);
    }

    @Override // com.daaw.VisualElement
    public void readProperties(PropertyGroup propertyGroup) {
    }

    @Override // com.daaw.VisualElement
    public void writeProperties(PropertyGroup propertyGroup, ErrorReporter errorReporter) {
    }
}
