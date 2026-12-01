/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package g4_client.beans;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author Kevin Martin
 */
@Entity
@Table(name = "t_loguser")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Loguser.findAll", query = "SELECT l FROM Loguser l"),
    @NamedQuery(name = "Loguser.findByPKLogUser", query = "SELECT l FROM Loguser l WHERE l.pKLogUser = :pKLogUser"),
    @NamedQuery(name = "Loguser.findByIdBadge", query = "SELECT l FROM Loguser l WHERE l.idBadge = :idBadge"),
    @NamedQuery(name = "Loguser.findByDate", query = "SELECT l FROM Loguser l WHERE l.date = :date")})
public class Loguser implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "PK_LogUser")
    private Integer pKLogUser;
    @Basic(optional = false)
    @Column(name = "idBadge")
    private String idBadge;
    @Basic(optional = false)
    @Column(name = "date")
    @Temporal(TemporalType.DATE)
    private Date date;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "fKLogUser")
    private List<Photo> photoList;

    public Loguser() {
    }

    public Loguser(Integer pKLogUser) {
        this.pKLogUser = pKLogUser;
    }

    public Loguser(Integer pKLogUser, String idBadge, Date date) {
        this.pKLogUser = pKLogUser;
        this.idBadge = idBadge;
        this.date = date;
    }

    public Integer getPKLogUser() {
        return pKLogUser;
    }

    public void setPKLogUser(Integer pKLogUser) {
        this.pKLogUser = pKLogUser;
    }

    public String getIdBadge() {
        return idBadge;
    }

    public void setIdBadge(String idBadge) {
        this.idBadge = idBadge;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    @XmlTransient
    public List<Photo> getPhotoList() {
        return photoList;
    }

    public void setPhotoList(List<Photo> photoList) {
        this.photoList = photoList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (pKLogUser != null ? pKLogUser.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Loguser)) {
            return false;
        }
        Loguser other = (Loguser) object;
        if ((this.pKLogUser == null && other.pKLogUser != null) || (this.pKLogUser != null && !this.pKLogUser.equals(other.pKLogUser))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "g4_client.Loguser[ pKLogUser=" + pKLogUser + " ]";
    }
    
}
