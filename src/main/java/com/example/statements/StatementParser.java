package com.example.statements;

import java.io.InputStream;
import java.math.BigDecimal;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/** Reads ISO 20022 camt.053 end-of-day statements. */
@Component
public class StatementParser {

    private static final String CAMT = "*";

    public StatementSummary parse(InputStream xml) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        factory.setXIncludeAware(false);
        factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
        factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(xml);

        String iban = text(doc.getElementsByTagNameNS(CAMT, "IBAN"));
        BigDecimal closing = BigDecimal.ZERO;
        String currency = "";
        NodeList balances = doc.getElementsByTagNameNS(CAMT, "Bal");
        for (int i = 0; i < balances.getLength(); i++) {
            Element bal = (Element) balances.item(i);
            if ("CLBD".equals(text(bal.getElementsByTagNameNS(CAMT, "Cd")))) {
                Element amt = (Element) bal.getElementsByTagNameNS(CAMT, "Amt").item(0);
                closing = new BigDecimal(amt.getTextContent().trim());
                currency = amt.getAttribute("Ccy");
            }
        }
        int entries = doc.getElementsByTagNameNS(CAMT, "Ntry").getLength();
        return new StatementSummary(iban, currency, closing, entries);
    }

    private static String text(NodeList nodes) {
        return nodes.getLength() == 0 ? "" : nodes.item(0).getTextContent().trim();
    }
}
