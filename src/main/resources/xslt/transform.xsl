<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="2.0"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
                xmlns:test="test"
                exclude-result-prefixes="test">

    <xsl:template match="@*|node()">
        <xsl:copy>
            <xsl:apply-templates select="@*|node()"/>
        </xsl:copy>
    </xsl:template>

    <xsl:template match="test:Create">
        <xsl:copy>
            <xsl:apply-templates select="@*|node()"/>
            <xsl:if test="test:CustomerId='123456789'">
                <VIPCustomer xmlns="test">true</VIPCustomer>
            </xsl:if>
        </xsl:copy>
    </xsl:template>

    <xsl:template match="test:ServiceDetails">
        <xsl:copy>
            <xsl:apply-templates select="@*|node()"/>
            <xsl:if test="test:PlanType='5G' and not(test:DataLimit)">
                <SpecialOffer xmlns="test">ExtraData</SpecialOffer>
            </xsl:if>
        </xsl:copy>
    </xsl:template>

    <xsl:template match="test:RoamingEnabled[not(ancestor::test:CustomerDetails/test:Address/test:Country='Sweden')]"/>

    <xsl:template match="test:CustomerDetails">
        <xsl:copy>
            <xsl:apply-templates select="@*|node()"/>
            <xsl:variable name="contact" select="normalize-space(test:ContactNumber)"/>
            <xsl:if test="not(matches($contact, '^\+\d{11,15}$'))">
                <Error xmlns="test">InvalidContactNumber</Error>
            </xsl:if>
        </xsl:copy>
    </xsl:template>

</xsl:stylesheet>
