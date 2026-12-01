/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package g4_client.beans;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Kevin Martin
 */
@Entity
@Table(name = "t_photo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Photo.findAll", query = "SELECT p FROM Photo p"),
    @NamedQuery(name = "Photo.findByPKPhoto", query = "SELECT p FROM Photo p WHERE p.pKPhoto = :pKPhoto"),
    @NamedQuery(name = "Photo.findByDateCreation", query = "SELECT p FROM Photo p WHERE p.dateCreation = :dateCreation")})
public class Photo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "PK_Photo")
    private Integer pKPhoto;
    @Basic(optional = false)
    @Lob
    @Column(name = "photo")
    private byte[] photo;
    @Basic(optional = false)
    @Column(name = "date_creation")
    @Temporal(TemporalType.DATE)
    private Date dateCreation;
    @JoinColumn(name = "FK_LogUser", referencedColumnName = "PK_LogUser")
    @ManyToOne(optional = false)
    private Loguser fKLogUser;

    public Photo() {
    }

    public Photo(Integer pKPhoto) {
        this.pKPhoto = pKPhoto;
    }

    public Photo(byte[] photo, Date dateCreation) {
        this.photo = photo;
        this.dateCreation = dateCreation;
    }

    public Photo(byte[] photo, Date dateCreation, Loguser fKLogUser) {
        this.photo = photo;
        this.dateCreation = dateCreation;
        this.fKLogUser = fKLogUser;
    }
    
    

    public Integer getPKPhoto() {
        return pKPhoto;
    }

    public void setPKPhoto(Integer pKPhoto) {
        this.pKPhoto = pKPhoto;
    }

    public byte[] getPhoto() {
        return photo;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    public Date getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Loguser getFKLogUser() {
        return fKLogUser;
    }

    public void setFKLogUser(Loguser fKLogUser) {
        this.fKLogUser = fKLogUser;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (pKPhoto != null ? pKPhoto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Photo)) {
            return false;
        }
        Photo other = (Photo) object;
        if ((this.pKPhoto == null && other.pKPhoto != null) || (this.pKPhoto != null && !this.pKPhoto.equals(other.pKPhoto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "g4_client.Photo[ pKPhoto=" + pKPhoto + " ]";
    }
    
}
