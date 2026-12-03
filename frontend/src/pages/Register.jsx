import React, { useState } from 'react'
import {
  User,
  MapPin,
  GraduationCap,
  Briefcase,
  FolderGit2,
  Wrench,
  ShieldCheck,
  Compass,
  Award,
  ChevronRight,
  ChevronLeft,
  Plus,
  Trash2,
  CheckCircle2,
  AlertCircle,
  Eye,
  EyeOff,
  Sparkles,
  Pencil,
  ExternalLink,
  ArrowRight,
  Upload,
  FileText,
  Globe,
  Calendar,
  Headphones,
  CreditCard,
  X,
} from 'lucide-react'
import {
  COUNTRY_CONFIG,
  EXPERIENCE_MODES,
  PROJECT_TYPES,
  SKILL_CATEGORIES,
  PROFICIENCY_LEVELS,
  SKILL_CONTEXTS,
  SKILL_RECENCY,
  WORK_ARRANGEMENTS,
  EMPLOYMENT_TYPES,
  START_AVAILABILITY,
  createEmptyEducation,
  createEmptyExperience,
  createEmptyProject,
  createEmptySkill,
  createEmptyCertification,
  getActiveSteps,
} from './registerData'
import './Register.css'

const STEP_ICONS = {
  basic: User,
  address: MapPin,
  education: GraduationCap,
  experience: Briefcase,
  projects: FolderGit2,
  skills: Wrench,
  workAuth: ShieldCheck,
  preferences: Compass,
  certifications: Award,
}

export default function Register({ onNavigateToLogin }) {
  // 'country' | 'stepper' | 'preview' | 'specialist' | 'plans' | 'done'
  const [viewMode, setViewMode] = useState('country')
  const [countryCode, setCountryCode] = useState('IN')
  const [stepIndex, setStepIndex] = useState(0)
  const [isEditingFromPreview, setIsEditingFromPreview] = useState(false)
  const [showPassword, setShowPassword] = useState(false)
  const [error, setError] = useState('')
  const [selectedPlan, setSelectedPlan] = useState('pro')
  const isDevMode = import.meta.env.DEV
  const [bypassValidation, setBypassValidation] = useState(false)
  const [openDropdown, setOpenDropdown] = useState(null) // 'workArrangement' | 'employmentType' | null

  const country = COUNTRY_CONFIG[countryCode]
  const activeSteps = getActiveSteps(countryCode)
  const currentStep = activeSteps[stepIndex] || activeSteps[0]

  // Step 1: Basic Personal Information
  const [basicInfo, setBasicInfo] = useState({
    fullName: '',
    firstName: '',
    lastName: '',
    email: '',
    password: '',
    phone: '',
    dob: '',
    gender: '',
    linkedinUrl: '',
    githubUrl: '',
    portfolioUrl: '',
  })

  // Step 2 (US Only): Current Address
  const [address, setAddress] = useState({
    street: '',
    city: '',
    state: '',
    zipCode: '',
  })

  // Step 3: Education Details (Multiple records)
  const [educations, setEducations] = useState([createEmptyEducation()])

  // Step 4: Experience (Conditional)
  const [experienceMode, setExperienceMode] = useState(null) // 'fulltime' | 'internship' | 'both' | 'none'
  const [experiences, setExperiences] = useState([createEmptyExperience()])

  // Step 5: Projects (Conditional + Multiple entries)
  const [hasProjects, setHasProjects] = useState(null) // null | true | false
  const [projects, setProjects] = useState([createEmptyProject()])

  // Step 6: Skills (Categorized)
  const [activeSkillCategory, setActiveSkillCategory] = useState('programming')
  const [skills, setSkills] = useState([createEmptySkill('programming')])

  // Step 7 (US Only): Work Authorization
  const [workAuth, setWorkAuth] = useState({
    visaStatus: '',
    authorizedToWork: '',
    visaExpiryDate: '',
  })

  // Step 8: Work Preferences
  const [preferences, setPreferences] = useState({
    targetRoles: '',
    preferredLocations: [],
    locationInput: '',
    workArrangement: ['Hybrid'],
    employmentType: ['Full-time'],
    salaryExpectation: '',
    startAvailability: 'Immediately',
    startDate: '',
  })

  // Step 9: Certifications & Resume Upload
  const [certifications, setCertifications] = useState([])
  const [resumeFile, setResumeFile] = useState(null)

  // Post-review specialist choice
  const [needsSpecialist, setNeedsSpecialist] = useState(null) // null | true | false

  // Generic field updaters
  const updateBasic = (field, value) => setBasicInfo(prev => ({ ...prev, [field]: value }))
  const updateAddress = (field, value) => setAddress(prev => ({ ...prev, [field]: value }))
  const updateWorkAuth = (field, value) => setWorkAuth(prev => ({ ...prev, [field]: value }))
  const updatePref = (field, value) => setPreferences(prev => ({ ...prev, [field]: value }))

  const togglePrefOption = (field, option) => {
    setPreferences(prev => {
      const current = Array.isArray(prev[field]) ? prev[field] : []
      const exists = current.includes(option)
      return {
        ...prev,
        [field]: exists ? current.filter(item => item !== option) : [...current, option],
      }
    })
  }

  // Education list handlers
  const updateEducation = (idx, field, value) => {
    setEducations(prev => prev.map((item, i) => (i === idx ? { ...item, [field]: value } : item)))
  }

  // Experience list handlers
  const updateExperience = (idx, field, value) => {
    setExperiences(prev => prev.map((item, i) => (i === idx ? { ...item, [field]: value } : item)))
  }

  const updateExperienceTask = (expIdx, taskIdx, value) => {
    setExperiences(prev =>
      prev.map((exp, i) => {
        if (i !== expIdx) return exp
        const nextTasks = [...exp.tasks]
        nextTasks[taskIdx] = value
        return { ...exp, tasks: nextTasks }
      })
    )
  }

  const addExperienceTask = (expIdx) => {
    setExperiences(prev =>
      prev.map((exp, i) => (i === expIdx ? { ...exp, tasks: [...exp.tasks, ''] } : exp))
    )
  }

  const removeExperienceTask = (expIdx, taskIdx) => {
    setExperiences(prev =>
      prev.map((exp, i) => {
        if (i !== expIdx) return exp
        return { ...exp, tasks: exp.tasks.filter((_, t) => t !== taskIdx) }
      })
    )
  }

  // Project list handlers
  const updateProject = (idx, field, value) => {
    setProjects(prev => prev.map((item, i) => (i === idx ? { ...item, [field]: value } : item)))
  }

  const updateProjectFeature = (projIdx, featIdx, value) => {
    setProjects(prev =>
      prev.map((proj, i) => {
        if (i !== projIdx) return proj
        const nextFeatures = [...proj.features]
        nextFeatures[featIdx] = value
        return { ...proj, features: nextFeatures }
      })
    )
  }

  const addProjectFeature = (projIdx) => {
    setProjects(prev =>
      prev.map((proj, i) => (i === projIdx ? { ...proj, features: [...proj.features, ''] } : proj))
    )
  }

  const removeProjectFeature = (projIdx, featIdx) => {
    setProjects(prev =>
      prev.map((proj, i) => {
        if (i !== projIdx) return proj
        return { ...proj, features: proj.features.filter((_, f) => f !== featIdx) }
      })
    )
  }

  // Skill list handlers
  const updateSkill = (idx, field, value) => {
    setSkills(prev => prev.map((item, i) => (i === idx ? { ...item, [field]: value } : item)))
  }

  const addSkillInCategory = (categoryId) => {
    setSkills(prev => [...prev, createEmptySkill(categoryId)])
  }

  // Location tag handlers
  const addPreferredLocation = () => {
    const loc = preferences.locationInput.trim()
    if (!loc) return
    if (!preferences.preferredLocations.includes(loc)) {
      setPreferences(prev => ({
        ...prev,
        preferredLocations: [...prev.preferredLocations, loc],
        locationInput: '',
      }))
    } else {
      updatePref('locationInput', '')
    }
  }

  const removePreferredLocation = (loc) => {
    setPreferences(prev => ({
      ...prev,
      preferredLocations: prev.preferredLocations.filter(l => l !== loc),
    }))
  }

  // Certification handlers
  const updateCertification = (idx, field, value) => {
    setCertifications(prev => prev.map((item, i) => (i === idx ? { ...item, [field]: value } : item)))
  }

  // Validation per step
  const validateStep = (stepId) => {
    setError('')
    if (isDevMode && bypassValidation) return true
    if (stepId === 'basic') {
      const missing = []
      if (!basicInfo.fullName.trim()) missing.push('Full Name')
      if (!basicInfo.firstName.trim()) missing.push('First Name')
      if (!basicInfo.lastName.trim()) missing.push('Last Name')
      if (!basicInfo.email.trim()) missing.push('Email')
      if (!basicInfo.password.trim()) missing.push('Password')
      if (!basicInfo.phone.trim()) missing.push('Phone Number')
      if (!basicInfo.dob.trim()) missing.push('Date of Birth')
      if (!basicInfo.gender) missing.push('Gender')
      if (!basicInfo.linkedinUrl.trim()) missing.push('LinkedIn URL')

      if (missing.length > 0) {
        setError(`Please complete all required Basic Info fields: ${missing.join(', ')}.`)
        return false
      }
      if (basicInfo.password.length < 6) {
        setError('Password must be at least 6 characters.')
        return false
      }
    } else if (stepId === 'address') {
      const missing = []
      if (!address.street.trim()) missing.push('Street Address')
      if (!address.city.trim()) missing.push('City')
      if (!address.state.trim()) missing.push('State')
      if (!address.zipCode.trim()) missing.push('ZIP / Postal Code')
      if (missing.length > 0) {
        setError(`Please complete your US current address: ${missing.join(', ')}.`)
        return false
      }
    } else if (stepId === 'education') {
      const incompleteIdx = educations.findIndex(
        e =>
          !e.qualification.trim() ||
          !e.specialization.trim() ||
          !e.institution.trim() ||
          !e.universityBoard.trim() ||
          !e.status ||
          !e.startDate.trim() ||
          !e.completionDate.trim() ||
          !e.cgpa.trim()
      )
      if (incompleteIdx !== -1) {
        setError(`Please fill in all required fields for Qualification #${incompleteIdx + 1} (Qualification, Specialisation, Institution, University/Board, Status, Start Date, Completion Date, and CGPA/Percentage).`)
        return false
      }
    } else if (stepId === 'experience') {
      if (!experienceMode) {
        setError('Please select one of the experience options to continue.')
        return false
      }
      if (experienceMode !== 'none') {
        const incompleteIdx = experiences.findIndex(
          e =>
            !e.company.trim() ||
            !e.jobTitle.trim() ||
            !e.startDate.trim() ||
            (!e.currentlyWorking && !e.endDate.trim()) ||
            !e.rolePurpose.trim() ||
            !e.tasks.some(t => t.trim()) ||
            !e.technologiesUsed.trim() ||
            !e.implementation.trim() ||
            !e.individualContribution.trim() ||
            !e.resultOutcome.trim()
        )
        if (incompleteIdx !== -1) {
          setError(`Please complete all required fields and all 6 explanation questions for Experience #${incompleteIdx + 1}.`)
          return false
        }
      }
    } else if (stepId === 'projects') {
      if (hasProjects === null) {
        setError('Please select whether you have any projects to add.')
        return false
      }
      if (hasProjects === true) {
        const incompleteIdx = projects.findIndex(p => {
          const hasTech = p.languages.trim() || p.frameworks.trim() || p.databases.trim() || p.toolsLibraries.trim()
          const hasLink = p.githubUrl.trim() || p.liveDemoUrl.trim() || p.docsOrVideoUrl.trim()
          return (
            !p.title.trim() ||
            !p.type ||
            !p.description.trim() ||
            !hasTech ||
            !p.features.some(f => f.trim()) ||
            !p.individualContribution.trim() ||
            !p.apisIntegrations.trim() ||
            !hasLink
          )
        })
        if (incompleteIdx !== -1) {
          setError(`Please complete all required fields for Project #${incompleteIdx + 1} (Title, Type, Description, Technologies, Features, Individual Contribution, APIs/Integrations, and at least one Project Link).`)
          return false
        }
      }
    } else if (stepId === 'skills') {
      const validSkill = skills.some(s => s.name.trim())
      if (!validSkill) {
        setError('Please add at least one skill name.')
        return false
      }
    } else if (stepId === 'workAuth') {
      if (!workAuth.visaStatus.trim() || !workAuth.authorizedToWork) {
        setError('Please specify your Visa Status and US Work Authorization.')
        return false
      }
    } else if (stepId === 'preferences') {
      if (!preferences.targetRoles.trim()) {
        setError('Please enter at least one target role.')
        return false
      }
    }
    return true
  }

  const handleNext = () => {
    if (!validateStep(currentStep.id)) return
    if (stepIndex < activeSteps.length - 1) {
      setStepIndex(prev => prev + 1)
    } else {
      setViewMode('preview')
    }
  }

  const handleBack = () => {
    setError('')
    if (stepIndex > 0) {
      setStepIndex(prev => prev - 1)
    } else {
      setViewMode('country')
    }
  }

  const handleEditFromPreview = (stepId) => {
    setError('')
    const targetIdx = activeSteps.findIndex(s => s.id === stepId)
    if (targetIdx !== -1) {
      setStepIndex(targetIdx)
      setIsEditingFromPreview(true)
      setViewMode('stepper')
    }
  }

  const handleSaveAndReturnPreview = () => {
    if (!validateStep(currentStep.id)) return
    setIsEditingFromPreview(false)
    setViewMode('preview')
  }

  const handleSelectCountry = (code) => {
    setCountryCode(code)
    setStepIndex(0)
    setError('')
    setViewMode('stepper')
  }

  const handleResumeUpload = (e) => {
    const file = e.target.files?.[0]
    if (file) {
      setResumeFile({
        name: file.name,
        sizeKb: Math.max(1, Math.round(file.size / 1024)),
      })
    }
  }

  const handleFillSampleData = () => {
    const isUS = countryCode === 'US'
    setError('')
    setBasicInfo({
      fullName: isUS ? 'Alex Morgan' : 'Rahul Sharma',
      firstName: isUS ? 'Alex' : 'Rahul',
      lastName: isUS ? 'Morgan' : 'Sharma',
      email: isUS ? 'alex.morgan@example.com' : 'rahul.sharma@example.com',
      password: 'Password123',
      phone: isUS ? '(512) 555-0192' : '98765 43210',
      dob: isUS ? '05/14/02' : '14/05/02',
      gender: 'M',
      linkedinUrl: 'https://linkedin.com/in/sample-profile',
      githubUrl: 'https://github.com/sample-user',
      portfolioUrl: 'https://sample-portfolio.dev',
    })
    if (isUS) {
      setAddress({ street: '401 Congress Ave', city: 'Austin', state: 'Texas', zipCode: '78701' })
      setWorkAuth({ visaStatus: 'F-1 OPT', authorizedToWork: 'Yes', visaExpiryDate: '06/30/28' })
    }
    setEducations([{
      qualification: isUS ? 'B.S.' : 'B.Tech',
      specialization: 'Computer Science',
      institution: isUS ? 'UT Austin' : 'NIT Karnataka',
      universityBoard: isUS ? 'University of Texas' : 'NITK Deemed University',
      status: 'Graduated',
      startDate: isUS ? '08/20/21' : '20/08/21',
      completionDate: isUS ? '05/15/25' : '15/05/25',
      cgpa: isUS ? '3.85' : '8.75',
      institutionAddress: isUS ? 'Austin, TX' : 'Surathkal, Karnataka',
    }])
    setExperienceMode('internship')
    setHasProjects(true)
    setExperiences([{
      company: 'TechCorp Labs',
      jobTitle: 'Software Engineering Intern',
      startDate: isUS ? '05/01/24' : '01/05/24',
      endDate: isUS ? '08/01/24' : '01/08/24',
      currentlyWorking: false,
      rolePurpose: 'Built internal REST APIs for candidate profile analytics.',
      tasks: ['Designed Spring Boot endpoints for profile ingestion', 'Integrated PostgreSQL query optimization'],
      technologiesUsed: 'Java, Spring Boot, PostgreSQL, Git',
      implementation: 'Implemented controller-service-repository layers with unit tests.',
      individualContribution: 'Owned the profile validation and export module.',
      resultOutcome: 'Reduced API latency by 25% in staging benchmarks.',
    }])
    setProjects([{
      title: 'Student Management System',
      type: 'Academic',
      description: 'Full-stack portal for managing student enrollments and attendance.',
      languages: 'Java, JavaScript',
      frameworks: 'Spring Boot, React',
      databases: 'MySQL',
      toolsLibraries: 'Git, Docker, Postman',
      features: ['Role-based authentication', 'Automated attendance reports'],
      individualContribution: 'Built the React dashboard and Spring Boot REST backend.',
      apisIntegrations: 'JWT Auth & Email Notification API',
      githubUrl: 'https://github.com/sample/student-mgmt',
      liveDemoUrl: 'https://student-mgmt-demo.vercel.app',
      docsOrVideoUrl: '',
    }])
    setSkills([
      { category: 'programming', name: 'Java', proficiency: 'Advanced', whereUsed: 'Internship', recency: 'Currently using', supportingRef: 'TechCorp Labs' },
      { category: 'frameworks', name: 'Spring Boot', proficiency: 'Intermediate', whereUsed: 'Project', recency: 'Currently using', supportingRef: 'Student Management System' },
    ])
    setPreferences({
      targetRoles: 'Java Developer, Backend Engineer',
      preferredLocations: isUS ? ['Austin', 'Remote'] : ['Bengaluru', 'Hyderabad'],
      locationInput: '',
      workArrangement: ['Hybrid'],
      employmentType: ['Full-time'],
      salaryExpectation: isUS ? '85,000 / year' : '8,00,000 / year',
      startAvailability: 'Immediately',
      startDate: '',
    })
  }

  // ==================== COUNTRY GET STARTED VIEW ====================
  if (viewMode === 'country') {
    return (
      <div className="stepper-viewport">
        <div className="stepper-card country-card">
          <div className="stepper-header">
            <div className="stepper-brand">
              <span className="brand-dot"></span>
              <span className="brand-title">UniqueRole • Get Started</span>
            </div>
            <button type="button" className="link-login-btn" onClick={onNavigateToLogin}>
              Already have an account? <strong>Log in</strong>
            </button>
          </div>

          <div className="country-body">
            <div className="country-icon-wrap">
              <Globe size={32} />
            </div>
            <h1>Select Your Region to Get Started</h1>
            <p>
              Your country selection automatically sets phone codes, date formats, address fields, and work authorization requirements.
            </p>

            <div className="country-grid">
              <button
                type="button"
                className={`country-option-card ${countryCode === 'IN' ? 'selected' : ''}`}
                onClick={() => handleSelectCountry('IN')}
              >
                <span className="country-flag">🇮🇳</span>
                <div className="country-meta">
                  <h3>India</h3>
                  <p>Phone code <strong>+91</strong> • Date <strong>DD/MM/YY</strong> • INR (₹)</p>
                </div>
                <ChevronRight size={20} className="country-arrow" />
              </button>

              <button
                type="button"
                className={`country-option-card ${countryCode === 'US' ? 'selected' : ''}`}
                onClick={() => handleSelectCountry('US')}
              >
                <span className="country-flag">🇺🇸</span>
                <div className="country-meta">
                  <h3>United States</h3>
                  <p>Phone code <strong>+1</strong> • Date <strong>MM/DD/YY</strong> • Address & Visa Auth</p>
                </div>
                <ChevronRight size={20} className="country-arrow" />
              </button>
            </div>
          </div>
        </div>
      </div>
    )
  }

  return (
    <div className="stepper-viewport">
      <div className="stepper-card">
        {/* Top Header */}
        <div className="stepper-header">
          <div className="stepper-brand">
            <span className="brand-dot"></span>
            <span className="brand-title">UniqueRole Candidate Registration</span>
            <button
              type="button"
              className="country-pill-btn"
              onClick={() => setViewMode('country')}
              title="Change country"
            >
              {countryCode === 'IN' ? '🇮🇳 India (+91)' : '🇺🇸 United States (+1)'}
            </button>
          </div>
          <button type="button" className="link-login-btn" onClick={onNavigateToLogin}>
            Already have an account? <strong>Log in</strong>
          </button>
        </div>

        {/* Dev / Review Toolbar (ONLY visible in local development, never in production) */}
        {isDevMode && (
          <div className="dev-review-bar">
            <span className="dev-review-label">Dev Review Mode:</span>
            <div className="dev-review-actions">
              <button
                type="button"
                className={`dev-pill-btn ${bypassValidation ? 'active' : ''}`}
                onClick={() => {
                  setBypassValidation(prev => !prev)
                  setError('')
                }}
              >
                Bypass Validation: {bypassValidation ? 'ON' : 'OFF'}
              </button>
              <button type="button" className="dev-pill-btn" onClick={handleFillSampleData}>
                Fill Sample Data
              </button>
              <button
                type="button"
                className="dev-pill-btn"
                onClick={() => {
                  setError('')
                  setViewMode(viewMode === 'preview' ? 'stepper' : 'preview')
                }}
              >
                {viewMode === 'preview' ? 'Back to Steps' : 'Jump to Preview'}
              </button>
            </div>
          </div>
        )}

        {/* Stepper Progress Bar */}
        {viewMode === 'stepper' && (
          <div className="stepper-nav-bar" style={{ gridTemplateColumns: `repeat(${activeSteps.length}, minmax(95px, 1fr))` }}>
            {activeSteps.map((step, idx) => {
              const Icon = STEP_ICONS[step.id] || User
              const isCompleted = idx < stepIndex
              const isCurrent = idx === stepIndex
              const canClick = (isDevMode && bypassValidation) || idx <= stepIndex
              return (
                <button
                  key={step.id}
                  type="button"
                  disabled={!canClick}
                  onClick={() => {
                    if (canClick) {
                      setError('')
                      setStepIndex(idx)
                    }
                  }}
                  className={`stepper-nav-item ${isCurrent ? 'active' : ''} ${isCompleted ? 'completed' : ''} ${canClick ? 'clickable' : ''}`}
                >
                  <div className="stepper-icon-circle">
                    <Icon size={15} />
                  </div>
                  <span className="stepper-label">{step.label}</span>
                </button>
              )
            })}
          </div>
        )}

        {/* Edit Mode Banner */}
        {isEditingFromPreview && viewMode === 'stepper' && (
          <div className="edit-mode-banner">
            <span>Editing this section from your profile review.</span>
            <button type="button" className="btn-return-preview" onClick={handleSaveAndReturnPreview}>
              Save & Return to Preview
            </button>
          </div>
        )}

        {/* Error Alert */}
        {error && (
          <div className="alert alert-danger" style={{ margin: '1rem 2rem 0' }}>
            <AlertCircle size={18} />
            <span>{error}</span>
          </div>
        )}

        {/* ==================== STEPPER BODY ==================== */}
        <div className="stepper-body">

          {/* ---------- STEP: BASIC PERSONAL INFORMATION ---------- */}
          {viewMode === 'stepper' && currentStep.id === 'basic' && (
            <div className="step-pane">
              <div className="step-intro">
                <h2>Step 1: Basic Personal Information</h2>
                <p>Enter your details accurately as per official documents.</p>
              </div>

              <div className="form-group">
                <label className="form-label">Full Name <span className="required-star">*</span></label>
                <input
                  type="text"
                  className="form-input"
                  placeholder="Full name"
                  value={basicInfo.fullName}
                  onChange={(e) => updateBasic('fullName', e.target.value)}
                />
              </div>

              <div className="form-grid-2">
                <div className="form-group">
                  <label className="form-label">First Name (as per documents) <span className="required-star">*</span></label>
                  <input
                    type="text"
                    className="form-input"
                    placeholder="First name"
                    value={basicInfo.firstName}
                    onChange={(e) => updateBasic('firstName', e.target.value)}
                  />
                </div>
                <div className="form-group">
                  <label className="form-label">Last Name (as per documents) <span className="required-star">*</span></label>
                  <input
                    type="text"
                    className="form-input"
                    placeholder="Last name"
                    value={basicInfo.lastName}
                    onChange={(e) => updateBasic('lastName', e.target.value)}
                  />
                </div>
              </div>

              <div className="form-grid-2">
                <div className="form-group">
                  <label className="form-label">Email (Used for applications) <span className="required-star">*</span></label>
                  <input
                    type="email"
                    className="form-input"
                    placeholder="name@example.com"
                    value={basicInfo.email}
                    onChange={(e) => updateBasic('email', e.target.value)}
                  />
                </div>

                <div className="form-group">
                  <label className="form-label">Password <span className="required-star">*</span></label>
                  <div className="input-container">
                    <input
                      type={showPassword ? 'text' : 'password'}
                      className="form-input has-icon-right"
                      placeholder="Minimum 6 characters"
                      value={basicInfo.password}
                      onChange={(e) => updateBasic('password', e.target.value)}
                    />
                    <button
                      type="button"
                      className="input-toggle-btn"
                      onClick={() => setShowPassword(!showPassword)}
                    >
                      {showPassword ? <EyeOff size={16} /> : <Eye size={16} />}
                    </button>
                  </div>
                </div>
              </div>

              <div className="form-grid-2">
                <div className="form-group">
                  <label className="form-label">Phone Number <span className="required-star">*</span></label>
                  <div className="phone-input-group">
                    <span className="phone-code-prefix">{country.phoneCode}</span>
                    <input
                      type="tel"
                      className="form-input phone-number-input"
                      placeholder={countryCode === 'IN' ? '98765 43210' : '(555) 123-4567'}
                      value={basicInfo.phone}
                      onChange={(e) => updateBasic('phone', e.target.value)}
                    />
                  </div>
                </div>

                <div className="form-group">
                  <label className="form-label">Current Country (Auto-reflected)</label>
                  <input
                    type="text"
                    className="form-input readonly-input"
                    value={country.name}
                    readOnly
                  />
                </div>
              </div>

              <div className="form-grid-2">
                <div className="form-group">
                  <label className="form-label">Date of Birth (as per documents) <span className="required-star">*</span></label>
                  <input
                    type="text"
                    className="form-input"
                    placeholder={country.datePlaceholder}
                    value={basicInfo.dob}
                    onChange={(e) => updateBasic('dob', e.target.value)}
                  />
                </div>

                <div className="form-group">
                  <label className="form-label">Gender <span className="required-star">*</span></label>
                  <select
                    className="form-input"
                    value={basicInfo.gender}
                    onChange={(e) => updateBasic('gender', e.target.value)}
                  >
                    <option value="">Select gender</option>
                    <option value="M">Male (M)</option>
                    <option value="F">Female (F)</option>
                    <option value="Other">Other</option>
                    <option value="Prefer not to say">Prefer not to say</option>
                  </select>
                </div>
              </div>

              <div className="form-grid-3">
                <div className="form-group">
                  <label className="form-label">LinkedIn (Actively using) <span className="required-star">*</span></label>
                  <input
                    type="url"
                    className="form-input"
                    placeholder="https://linkedin.com/in/..."
                    value={basicInfo.linkedinUrl}
                    onChange={(e) => updateBasic('linkedinUrl', e.target.value)}
                  />
                </div>

                <div className="form-group">
                  <label className="form-label">GitHub (Has all your work)</label>
                  <input
                    type="url"
                    className="form-input"
                    placeholder="https://github.com/..."
                    value={basicInfo.githubUrl}
                    onChange={(e) => updateBasic('githubUrl', e.target.value)}
                  />
                </div>

                <div className="form-group">
                  <label className="form-label">Portfolio (Optional)</label>
                  <input
                    type="url"
                    className="form-input"
                    placeholder="https://yourportfolio.dev"
                    value={basicInfo.portfolioUrl}
                    onChange={(e) => updateBasic('portfolioUrl', e.target.value)}
                  />
                </div>
              </div>
            </div>
          )}

          {/* ---------- STEP: US CURRENT ADDRESS (US ONLY) ---------- */}
          {viewMode === 'stepper' && currentStep.id === 'address' && (
            <div className="step-pane">
              <div className="step-intro">
                <h2>Current Address (United States)</h2>
                <p>Required for US-based candidates. Country and country code (+1) are automatically reflected.</p>
              </div>

              <div className="form-group">
                <label className="form-label">Street Address <span className="required-star">*</span></label>
                <input
                  type="text"
                  className="form-input"
                  placeholder="e.g. 742 Evergreen Terrace, Apt 4B"
                  value={address.street}
                  onChange={(e) => updateAddress('street', e.target.value)}
                />
              </div>

              <div className="form-grid-2">
                <div className="form-group">
                  <label className="form-label">City <span className="required-star">*</span></label>
                  <input
                    type="text"
                    className="form-input"
                    placeholder="e.g. Austin"
                    value={address.city}
                    onChange={(e) => updateAddress('city', e.target.value)}
                  />
                </div>

                <div className="form-group">
                  <label className="form-label">State <span className="required-star">*</span></label>
                  <input
                    type="text"
                    className="form-input"
                    placeholder="e.g. Texas"
                    value={address.state}
                    onChange={(e) => updateAddress('state', e.target.value)}
                  />
                </div>
              </div>

              <div className="form-grid-3">
                <div className="form-group">
                  <label className="form-label">Country (Auto-reflected)</label>
                  <input type="text" className="form-input readonly-input" value="United States" readOnly />
                </div>

                <div className="form-group">
                  <label className="form-label">ZIP / Postal Code <span className="required-star">*</span></label>
                  <input
                    type="text"
                    className="form-input"
                    placeholder="e.g. 78701"
                    value={address.zipCode}
                    onChange={(e) => updateAddress('zipCode', e.target.value)}
                  />
                </div>

                <div className="form-group">
                  <label className="form-label">Country Code</label>
                  <input type="text" className="form-input readonly-input" value="+1" readOnly />
                </div>
              </div>
            </div>
          )}

          {/* ---------- STEP: EDUCATION DETAILS ---------- */}
          {viewMode === 'stepper' && currentStep.id === 'education' && (
            <div className="step-pane">
              <div className="step-intro">
                <h2>Education Details</h2>
                <p>Add all graduate and professional qualifications. Date format: <strong>{country.dateFormat}</strong>.</p>
              </div>

              {educations.map((edu, idx) => (
                <div key={idx} className="experience-card-item">
                  <div className="item-header">
                    <h4>Qualification #{idx + 1}</h4>
                    {educations.length > 1 && (
                      <button
                        type="button"
                        className="btn-remove"
                        onClick={() => setEducations(prev => prev.filter((_, i) => i !== idx))}
                      >
                        <Trash2 size={15} /> Remove
                      </button>
                    )}
                  </div>

                  <div className="form-grid-2">
                    <div className="form-group">
                      <label className="form-label">Qualification <span className="required-star">*</span></label>
                      <input
                        type="text"
                        className="form-input"
                        placeholder="e.g. B.Tech"
                        value={edu.qualification}
                        onChange={(e) => updateEducation(idx, 'qualification', e.target.value)}
                      />
                    </div>
                    <div className="form-group">
                      <label className="form-label">Specialisation / Major <span className="required-star">*</span></label>
                      <input
                        type="text"
                        className="form-input"
                        placeholder="e.g. Computer Science"
                        value={edu.specialization}
                        onChange={(e) => updateEducation(idx, 'specialization', e.target.value)}
                      />
                    </div>
                  </div>

                  <div className="form-grid-2">
                    <div className="form-group">
                      <label className="form-label">Institution (College / University Name) <span className="required-star">*</span></label>
                      <input
                        type="text"
                        className="form-input"
                        placeholder="College or university name"
                        value={edu.institution}
                        onChange={(e) => updateEducation(idx, 'institution', e.target.value)}
                      />
                    </div>
                    <div className="form-group">
                      <label className="form-label">University / Board <span className="required-star">*</span></label>
                      <input
                        type="text"
                        className="form-input"
                        placeholder="Affiliated university or board"
                        value={edu.universityBoard}
                        onChange={(e) => updateEducation(idx, 'universityBoard', e.target.value)}
                      />
                    </div>
                  </div>

                  <div className="form-grid-3">
                    <div className="form-group">
                      <label className="form-label">Current Status <span className="required-star">*</span></label>
                      <select
                        className="form-input"
                        value={edu.status}
                        onChange={(e) => updateEducation(idx, 'status', e.target.value)}
                      >
                        <option value="Graduated">Graduated</option>
                        <option value="Pursuing">Pursuing</option>
                      </select>
                    </div>

                    <div className="form-group">
                      <label className="form-label">Start Date ({country.dateFormat}) <span className="required-star">*</span></label>
                      <input
                        type="text"
                        className="form-input"
                        placeholder={country.datePlaceholder}
                        value={edu.startDate}
                        onChange={(e) => updateEducation(idx, 'startDate', e.target.value)}
                      />
                    </div>

                    <div className="form-group">
                      <label className="form-label">
                        {edu.status === 'Pursuing' ? `Expected Completion Date (${country.dateFormat})` : `Completion Date (${country.dateFormat})`} <span className="required-star">*</span>
                      </label>
                      <input
                        type="text"
                        className="form-input"
                        placeholder={country.datePlaceholder}
                        value={edu.completionDate}
                        onChange={(e) => updateEducation(idx, 'completionDate', e.target.value)}
                      />
                    </div>
                  </div>

                  <div className="form-grid-2">
                    <div className="form-group">
                      <label className="form-label">CGPA / Percentage <span className="required-star">*</span></label>
                      <input
                        type="text"
                        className="form-input"
                        placeholder="e.g. 8.75"
                        value={edu.cgpa}
                        onChange={(e) => updateEducation(idx, 'cgpa', e.target.value)}
                      />
                    </div>
                    <div className="form-group">
                      <label className="form-label">Address of Institution (Full Address)</label>
                      <input
                        type="text"
                        className="form-input"
                        placeholder="Full campus address"
                        value={edu.institutionAddress}
                        onChange={(e) => updateEducation(idx, 'institutionAddress', e.target.value)}
                      />
                    </div>
                  </div>
                </div>
              ))}

              <button
                type="button"
                className="btn btn-outline btn-add-more"
                onClick={() => setEducations(prev => [...prev, createEmptyEducation()])}
              >
                <Plus size={16} /> Add Another Education Record
              </button>
            </div>
          )}

          {/* ---------- STEP: EXPERIENCE (CONDITIONAL) ---------- */}
          {viewMode === 'stepper' && currentStep.id === 'experience' && (
            <div className="step-pane">
              <div className="step-intro">
                <h2>Work & Internship Experience</h2>
                <p>Select your experience level. If you have no professional experience yet, we will skip directly to projects.</p>
              </div>

              <div className="experience-decision-box">
                <p className="decision-title">What best describes your professional experience?</p>
                <div className="decision-options-4">
                  {EXPERIENCE_MODES.map(mode => (
                    <button
                      key={mode.id}
                      type="button"
                      className={`decision-btn ${experienceMode === mode.id ? 'selected' : ''}`}
                      onClick={() => setExperienceMode(mode.id)}
                    >
                      <span className="radio-dot"></span>
                      <div>
                        <strong>{mode.title}</strong>
                        <p>{mode.desc}</p>
                      </div>
                    </button>
                  ))}
                </div>
              </div>

              {experienceMode && experienceMode !== 'none' && (
                <div>
                  {experiences.map((exp, idx) => (
                    <div key={idx} className="experience-card-item">
                      <div className="item-header">
                        <h4>Experience Record #{idx + 1}</h4>
                        {experiences.length > 1 && (
                          <button
                            type="button"
                            className="btn-remove"
                            onClick={() => setExperiences(prev => prev.filter((_, i) => i !== idx))}
                          >
                            <Trash2 size={15} /> Remove
                          </button>
                        )}
                      </div>

                      <div className="form-grid-2">
                        <div className="form-group">
                          <label className="form-label">Company / Organisation Name <span className="required-star">*</span></label>
                          <input
                            type="text"
                            className="form-input"
                            placeholder="e.g. Infosys, Acme Corp"
                            value={exp.company}
                            onChange={(e) => updateExperience(idx, 'company', e.target.value)}
                          />
                        </div>
                        <div className="form-group">
                          <label className="form-label">Job Title / Designation <span className="required-star">*</span></label>
                          <input
                            type="text"
                            className="form-input"
                            placeholder="e.g. Java Developer Intern"
                            value={exp.jobTitle}
                            onChange={(e) => updateExperience(idx, 'jobTitle', e.target.value)}
                          />
                        </div>
                      </div>

                      <div className="form-grid-2">
                        <div className="form-group">
                          <label className="form-label">Start Date ({country.dateFormat}) <span className="required-star">*</span></label>
                          <input
                            type="text"
                            className="form-input"
                            placeholder={country.datePlaceholder}
                            value={exp.startDate}
                            onChange={(e) => updateExperience(idx, 'startDate', e.target.value)}
                          />
                        </div>
                        <div className="form-group">
                          <div className="form-label">
                            <span>End Date ({country.dateFormat}) <span className="required-star">*</span></span>
                            <label className="inline-check">
                              <input
                                type="checkbox"
                                checked={exp.currentlyWorking}
                                onChange={(e) => updateExperience(idx, 'currentlyWorking', e.target.checked)}
                              />
                              <span>Present</span>
                            </label>
                          </div>
                          <input
                            type="text"
                            className="form-input"
                            placeholder={exp.currentlyWorking ? 'Currently working' : country.datePlaceholder}
                            disabled={exp.currentlyWorking}
                            value={exp.currentlyWorking ? 'Present' : exp.endDate}
                            onChange={(e) => updateExperience(idx, 'endDate', e.target.value)}
                          />
                        </div>
                      </div>

                      {/* Structured 6-Question Deep Reflection */}
                      <div className="structured-prompts-box">
                        <div className="prompts-heading">Now explain what you actually did</div>
                        <p className="prompts-sub">Do not write only "Worked on Java development." Answer in your own words:</p>

                        <div className="form-group">
                          <label className="form-label">1. What was the main purpose of your role? <span className="required-star">*</span></label>
                          <textarea
                            className="form-input"
                            rows={2}
                            placeholder="What work were you assigned to do? What problem or business requirement were you supporting?"
                            value={exp.rolePurpose}
                            onChange={(e) => updateExperience(idx, 'rolePurpose', e.target.value)}
                          />
                        </div>

                        <div className="form-group">
                          <label className="form-label">2. What specific tasks did you perform? <span className="required-star">*</span></label>
                          <div className="dynamic-list-stack">
                            {exp.tasks.map((task, tIdx) => (
                              <div key={tIdx} className="dynamic-list-row">
                                <input
                                  type="text"
                                  className="form-input"
                                  placeholder={`Task ${tIdx + 1}: What did you build or work on?`}
                                  value={task}
                                  onChange={(e) => updateExperienceTask(idx, tIdx, e.target.value)}
                                />
                                {exp.tasks.length > 1 && (
                                  <button
                                    type="button"
                                    className="icon-btn-remove"
                                    onClick={() => removeExperienceTask(idx, tIdx)}
                                    aria-label="Remove task"
                                  >
                                    <X size={16} />
                                  </button>
                                )}
                              </div>
                            ))}
                            <button
                              type="button"
                              className="btn-inline-add"
                              onClick={() => addExperienceTask(idx)}
                            >
                              <Plus size={14} /> Add another task
                            </button>
                          </div>
                        </div>

                        <div className="form-group">
                          <label className="form-label">3. Which technologies and tools did you use? (Specify where & how) <span className="required-star">*</span></label>
                          <input
                            type="text"
                            className="form-input"
                            placeholder="Java, Spring Boot, MySQL, Git..."
                            value={exp.technologiesUsed}
                            onChange={(e) => updateExperience(idx, 'technologiesUsed', e.target.value)}
                          />
                        </div>

                        <div className="form-group">
                          <label className="form-label">4. How did you implement your work? <span className="required-star">*</span></label>
                          <textarea
                            className="form-input"
                            rows={2}
                            placeholder="Explain the approach, components, workflow or technical steps you followed..."
                            value={exp.implementation}
                            onChange={(e) => updateExperience(idx, 'implementation', e.target.value)}
                          />
                        </div>

                        <div className="form-group">
                          <label className="form-label">5. What was your individual contribution? <span className="required-star">*</span></label>
                          <textarea
                            className="form-input"
                            rows={2}
                            placeholder="Were you working independently or in a team? Which parts did you personally handle?"
                            value={exp.individualContribution}
                            onChange={(e) => updateExperience(idx, 'individualContribution', e.target.value)}
                          />
                        </div>

                        <div className="form-group">
                          <label className="form-label">6. What was the result of your work? <span className="required-star">*</span></label>
                          <textarea
                            className="form-input"
                            rows={2}
                            placeholder="Mention outcomes, improvements or deliverables. Add measurable results only if you genuinely know them."
                            value={exp.resultOutcome}
                            onChange={(e) => updateExperience(idx, 'resultOutcome', e.target.value)}
                          />
                        </div>
                      </div>
                    </div>
                  ))}

                  <button
                    type="button"
                    className="btn btn-outline btn-add-more"
                    onClick={() => setExperiences(prev => [...prev, createEmptyExperience()])}
                  >
                    <Plus size={16} /> Add Another Experience Record
                  </button>
                </div>
              )}
            </div>
          )}

          {/* ---------- STEP: PROJECTS (CONDITIONAL) ---------- */}
          {viewMode === 'stepper' && currentStep.id === 'projects' && (
            <div className="step-pane">
              <div className="step-intro">
                <h2>Projects — Particularly Important for Freshers</h2>
                <p>Let us know if you have academic, personal, internship, hackathon, or open-source projects to showcase.</p>
              </div>

              {/* Yes / No Decision Switch */}
              <div className="experience-decision-box">
                <p className="decision-title">Do you have any projects to add? <span className="required-star">*</span></p>
                <div className="decision-options">
                  <button
                    type="button"
                    className={`decision-btn ${hasProjects === true ? 'selected' : ''}`}
                    onClick={() => setHasProjects(true)}
                  >
                    <span className="radio-dot"></span>
                    <div>
                      <strong>Yes, I have projects</strong>
                      <p>Academic, personal, internship, hackathon, or open-source projects.</p>
                    </div>
                  </button>

                  <button
                    type="button"
                    className={`decision-btn ${hasProjects === false ? 'selected' : ''}`}
                    onClick={() => setHasProjects(false)}
                  >
                    <span className="radio-dot"></span>
                    <div>
                      <strong>No, I don't have projects yet</strong>
                      <p>Skip this section and move directly to skills.</p>
                    </div>
                  </button>
                </div>
              </div>

              {hasProjects === true && (
                <div>
                  {projects.map((proj, idx) => (
                    <div key={idx} className="experience-card-item">
                      <div className="item-header">
                        <h4>Project #{idx + 1}</h4>
                        {projects.length > 1 && (
                          <button
                            type="button"
                            className="btn-remove"
                            onClick={() => setProjects(prev => prev.filter((_, i) => i !== idx))}
                          >
                            <Trash2 size={15} /> Remove
                          </button>
                        )}
                      </div>

                      <div className="form-grid-2">
                        <div className="form-group">
                          <label className="form-label">1. Project Title <span className="required-star">*</span></label>
                          <input
                            type="text"
                            className="form-input"
                            placeholder="e.g. Student Management System"
                            value={proj.title}
                            onChange={(e) => updateProject(idx, 'title', e.target.value)}
                          />
                        </div>
                        <div className="form-group">
                          <label className="form-label">2. Project Type <span className="required-star">*</span></label>
                          <select
                            className="form-input"
                            value={proj.type}
                            onChange={(e) => updateProject(idx, 'type', e.target.value)}
                          >
                            {PROJECT_TYPES.map(t => (
                              <option key={t} value={t}>{t}</option>
                            ))}
                          </select>
                        </div>
                      </div>

                      <div className="form-group">
                        <label className="form-label">3. What does your project do? <span className="required-star">*</span></label>
                        <textarea
                          className="form-input"
                          rows={2}
                          placeholder="Explain the main purpose and functionality in simple language..."
                          value={proj.description}
                          onChange={(e) => updateProject(idx, 'description', e.target.value)}
                        />
                      </div>

                      <label className="form-label" style={{ marginBottom: '0.4rem' }}>4. Technologies Used (Separated) <span className="required-star">*</span></label>
                      <div className="form-grid-2">
                        <div className="form-group">
                          <input
                            type="text"
                            className="form-input"
                            placeholder="Languages (e.g. Java, JavaScript)"
                            value={proj.languages}
                            onChange={(e) => updateProject(idx, 'languages', e.target.value)}
                          />
                        </div>
                        <div className="form-group">
                          <input
                            type="text"
                            className="form-input"
                            placeholder="Frameworks (e.g. Spring Boot, React)"
                            value={proj.frameworks}
                            onChange={(e) => updateProject(idx, 'frameworks', e.target.value)}
                          />
                        </div>
                        <div className="form-group">
                          <input
                            type="text"
                            className="form-input"
                            placeholder="Databases (e.g. MySQL, MongoDB)"
                            value={proj.databases}
                            onChange={(e) => updateProject(idx, 'databases', e.target.value)}
                          />
                        </div>
                        <div className="form-group">
                          <input
                            type="text"
                            className="form-input"
                            placeholder="Tools & Libraries (e.g. Git, Docker, Axios)"
                            value={proj.toolsLibraries}
                            onChange={(e) => updateProject(idx, 'toolsLibraries', e.target.value)}
                          />
                        </div>
                      </div>

                      <div className="form-group">
                        <label className="form-label">5. What features did you develop? <span className="required-star">*</span></label>
                        <div className="dynamic-list-stack">
                          {proj.features.map((feat, fIdx) => (
                            <div key={fIdx} className="dynamic-list-row">
                              <input
                                type="text"
                                className="form-input"
                                placeholder={`Feature ${fIdx + 1}: Explain what this feature does`}
                                value={feat}
                                onChange={(e) => updateProjectFeature(idx, fIdx, e.target.value)}
                              />
                              {proj.features.length > 1 && (
                                <button
                                  type="button"
                                  className="icon-btn-remove"
                                  onClick={() => removeProjectFeature(idx, fIdx)}
                                  aria-label="Remove feature"
                                >
                                  <X size={16} />
                                </button>
                              )}
                            </div>
                          ))}
                          <button
                            type="button"
                            className="btn-inline-add"
                            onClick={() => addProjectFeature(idx)}
                          >
                            <Plus size={14} /> Add another feature
                          </button>
                        </div>
                      </div>

                      <div className="form-group">
                        <label className="form-label">6. What was your individual contribution? <span className="required-star">*</span></label>
                        <textarea
                          className="form-input"
                          rows={2}
                          placeholder="If it was a team project, specify which components you personally developed..."
                          value={proj.individualContribution}
                          onChange={(e) => updateProject(idx, 'individualContribution', e.target.value)}
                        />
                      </div>

                      <div className="form-group">
                        <label className="form-label">7. Which APIs, integrations or external services did you use? <span className="required-star">*</span></label>
                        <input
                          type="text"
                          className="form-input"
                          placeholder="Mention API names and what information or functionality they provided (or 'None')..."
                          value={proj.apisIntegrations}
                          onChange={(e) => updateProject(idx, 'apisIntegrations', e.target.value)}
                        />
                      </div>

                      <label className="form-label" style={{ marginBottom: '0.4rem' }}>8. Project Links (At least 1 required) <span className="required-star">*</span></label>
                      <div className="form-grid-3">
                        <div className="form-group">
                          <input
                            type="url"
                            className="form-input"
                            placeholder="GitHub repository URL"
                            value={proj.githubUrl}
                            onChange={(e) => updateProject(idx, 'githubUrl', e.target.value)}
                          />
                        </div>
                        <div className="form-group">
                          <input
                            type="url"
                            className="form-input"
                            placeholder="Live demo URL"
                            value={proj.liveDemoUrl}
                            onChange={(e) => updateProject(idx, 'liveDemoUrl', e.target.value)}
                          />
                        </div>
                        <div className="form-group">
                          <input
                            type="url"
                            className="form-input"
                            placeholder="Docs or video demo URL"
                            value={proj.docsOrVideoUrl}
                            onChange={(e) => updateProject(idx, 'docsOrVideoUrl', e.target.value)}
                          />
                        </div>
                      </div>
                    </div>
                  ))}

                  <button
                    type="button"
                    className="btn btn-outline btn-add-more"
                    onClick={() => setProjects(prev => [...prev, createEmptyProject()])}
                  >
                    <Plus size={16} /> Add Another Project
                  </button>
                </div>
              )}
            </div>
          )}

          {/* ---------- STEP: CATEGORIZED SKILLS ---------- */}
          {viewMode === 'stepper' && currentStep.id === 'skills' && (
            <div className="step-pane">
              <div className="step-intro">
                <h2>Skills & Technical Knowledge</h2>
                <p>Select a category and add each skill with proficiency, context, and recency.</p>
              </div>

              <div className="skill-category-tabs">
                {SKILL_CATEGORIES.map(cat => {
                  const count = skills.filter(s => s.category === cat.id && s.name.trim()).length
                  return (
                    <button
                      key={cat.id}
                      type="button"
                      className={`skill-cat-pill ${activeSkillCategory === cat.id ? 'active' : ''}`}
                      onClick={() => setActiveSkillCategory(cat.id)}
                    >
                      <span>{cat.label}</span>
                      {count > 0 && <span className="cat-count-badge">{count}</span>}
                    </button>
                  )
                })}
              </div>

              {(() => {
                const activeCatObj = SKILL_CATEGORIES.find(c => c.id === activeSkillCategory)
                const catSkills = skills
                  .map((s, globalIdx) => ({ ...s, globalIdx }))
                  .filter(s => s.category === activeSkillCategory)

                return (
                  <div className="skill-category-panel">
                    <div className="skill-cat-header">
                      <div>
                        <h4>{activeCatObj.label}</h4>
                        <p>Examples: {activeCatObj.examples}</p>
                      </div>
                      <button
                        type="button"
                        className="btn btn-outline btn-sm"
                        onClick={() => addSkillInCategory(activeSkillCategory)}
                      >
                        <Plus size={14} /> Add Skill
                      </button>
                    </div>

                    {catSkills.length === 0 ? (
                      <div className="empty-skill-state">
                        <p>No skills added under <strong>{activeCatObj.label}</strong> yet.</p>
                        <button
                          type="button"
                          className="btn btn-secondary"
                          onClick={() => addSkillInCategory(activeSkillCategory)}
                        >
                          <Plus size={15} /> Add {activeCatObj.label} Skill
                        </button>
                      </div>
                    ) : (
                      catSkills.map((sk) => (
                        <div key={sk.globalIdx} className="skill-entry-card">
                          <div className="form-grid-3">
                            <div className="form-group">
                              <label className="form-label">Skill Name <span className="required-star">*</span></label>
                              <input
                                type="text"
                                className="form-input"
                                placeholder={`e.g. ${activeCatObj.examples.split(',')[0]}`}
                                value={sk.name}
                                onChange={(e) => updateSkill(sk.globalIdx, 'name', e.target.value)}
                              />
                            </div>
                            <div className="form-group">
                              <label className="form-label">Proficiency</label>
                              <select
                                className="form-input"
                                value={sk.proficiency}
                                onChange={(e) => updateSkill(sk.globalIdx, 'proficiency', e.target.value)}
                              >
                                {PROFICIENCY_LEVELS.map(lvl => (
                                  <option key={lvl} value={lvl}>{lvl}</option>
                                ))}
                              </select>
                            </div>
                            <div className="form-group">
                              <label className="form-label">Where Used</label>
                              <select
                                className="form-input"
                                value={sk.whereUsed}
                                onChange={(e) => updateSkill(sk.globalIdx, 'whereUsed', e.target.value)}
                              >
                                {SKILL_CONTEXTS.map(ctx => (
                                  <option key={ctx} value={ctx}>{ctx}</option>
                                ))}
                              </select>
                            </div>
                          </div>

                          <div className="form-grid-2">
                            <div className="form-group">
                              <label className="form-label">How Recently Used</label>
                              <select
                                className="form-input"
                                value={sk.recency}
                                onChange={(e) => updateSkill(sk.globalIdx, 'recency', e.target.value)}
                              >
                                {SKILL_RECENCY.map(rec => (
                                  <option key={rec} value={rec}>{rec}</option>
                                ))}
                              </select>
                            </div>
                            <div className="form-group">
                              <div className="form-label">
                                <span>Supporting Project / Experience (Optional)</span>
                                <button
                                  type="button"
                                  className="btn-remove"
                                  onClick={() => setSkills(prev => prev.filter((_, i) => i !== sk.globalIdx))}
                                >
                                  <Trash2 size={13} /> Remove
                                </button>
                              </div>
                              <input
                                type="text"
                                className="form-input"
                                placeholder="e.g. Student Management System"
                                value={sk.supportingRef}
                                onChange={(e) => updateSkill(sk.globalIdx, 'supportingRef', e.target.value)}
                              />
                            </div>
                          </div>
                        </div>
                      ))
                    )}
                  </div>
                )
              })()}
            </div>
          )}

          {/* ---------- STEP: WORK AUTHORIZATION (US ONLY) ---------- */}
          {viewMode === 'stepper' && currentStep.id === 'workAuth' && (
            <div className="step-pane">
              <div className="step-intro">
                <h2>Work Authorization (USA)</h2>
                <p>Provide your US work authorization and visa status details.</p>
              </div>

              <div className="form-grid-2">
                <div className="form-group">
                  <label className="form-label">Visa Status <span className="required-star">*</span></label>
                  <input
                    type="text"
                    className="form-input"
                    placeholder="e.g. F-1 OPT, H-1B, US Citizen, Green Card"
                    value={workAuth.visaStatus}
                    onChange={(e) => updateWorkAuth('visaStatus', e.target.value)}
                  />
                </div>

                <div className="form-group">
                  <label className="form-label">Work Authorization <span className="required-star">*</span></label>
                  <select
                    className="form-input"
                    value={workAuth.authorizedToWork}
                    onChange={(e) => updateWorkAuth('authorizedToWork', e.target.value)}
                  >
                    <option value="">Select Yes / No</option>
                    <option value="Yes">Yes, authorized to work in the US</option>
                    <option value="No">No, require sponsorship</option>
                  </select>
                </div>
              </div>

              <div className="form-group">
                <label className="form-label">Visa Expiry Date (Optional — {country.dateFormat})</label>
                <input
                  type="text"
                  className="form-input"
                  placeholder={country.datePlaceholder}
                  value={workAuth.visaExpiryDate}
                  onChange={(e) => updateWorkAuth('visaExpiryDate', e.target.value)}
                />
              </div>
            </div>
          )}

          {/* ---------- STEP: WORK PREFERENCES ---------- */}
          {viewMode === 'stepper' && currentStep.id === 'preferences' && (
            <div className="step-pane">
              <div className="step-intro">
                <h2>Work Preferences</h2>
                <p>Tell us your target roles, preferred locations, compensation expectations, and availability.</p>
              </div>

              <div className="form-group">
                <label className="form-label">Which roles are you targeting? <span className="required-star">*</span></label>
                <input
                  type="text"
                  className="form-input"
                  placeholder="e.g. Java Developer, Backend Engineer, Full Stack Developer"
                  value={preferences.targetRoles}
                  onChange={(e) => updatePref('targetRoles', e.target.value)}
                />
              </div>

              <div className="form-group">
                <label className="form-label">Preferred Locations (Add multiple)</label>
                <div className="location-input-row">
                  <input
                    type="text"
                    className="form-input"
                    placeholder={countryCode === 'IN' ? 'e.g. Bengaluru, Hyderabad, Pune' : 'e.g. Austin, Seattle, New York'}
                    value={preferences.locationInput}
                    onChange={(e) => updatePref('locationInput', e.target.value)}
                    onKeyDown={(e) => {
                      if (e.key === 'Enter') {
                        e.preventDefault()
                        addPreferredLocation()
                      }
                    }}
                  />
                  <button type="button" className="btn btn-secondary" onClick={addPreferredLocation}>
                    <Plus size={15} /> Add
                  </button>
                </div>
                {preferences.preferredLocations.length > 0 && (
                  <div className="location-chips-wrap">
                    {preferences.preferredLocations.map(loc => (
                      <span key={loc} className="location-chip">
                        {loc}
                        <button type="button" onClick={() => removePreferredLocation(loc)} aria-label={`Remove ${loc}`}>
                          <X size={12} />
                        </button>
                      </span>
                    ))}
                  </div>
                )}
              </div>

              <div className="form-grid-2">
                <div className="form-group">
                  <label className="form-label">Preferred Work Arrangement</label>
                  <div className="multi-select-dropdown">
                    <button
                      type="button"
                      className="form-input multi-select-trigger"
                      onClick={() => setOpenDropdown(prev => (prev === 'workArrangement' ? null : 'workArrangement'))}
                    >
                      <span>
                        {preferences.workArrangement.length > 0
                          ? preferences.workArrangement.join(', ')
                          : 'Select work arrangements'}
                      </span>
                      <ChevronRight
                        size={16}
                        className={`dropdown-chevron ${openDropdown === 'workArrangement' ? 'rotated' : ''}`}
                      />
                    </button>
                    {openDropdown === 'workArrangement' && (
                      <div className="multi-select-menu">
                        {WORK_ARRANGEMENTS.map(arr => (
                          <label key={arr} className="multi-select-option">
                            <input
                              type="checkbox"
                              checked={preferences.workArrangement.includes(arr)}
                              onChange={() => togglePrefOption('workArrangement', arr)}
                            />
                            <span>{arr}</span>
                          </label>
                        ))}
                      </div>
                    )}
                  </div>
                </div>

                <div className="form-group">
                  <label className="form-label">Employment Type</label>
                  <div className="multi-select-dropdown">
                    <button
                      type="button"
                      className="form-input multi-select-trigger"
                      onClick={() => setOpenDropdown(prev => (prev === 'employmentType' ? null : 'employmentType'))}
                    >
                      <span>
                        {preferences.employmentType.length > 0
                          ? preferences.employmentType.join(', ')
                          : 'Select employment types'}
                      </span>
                      <ChevronRight
                        size={16}
                        className={`dropdown-chevron ${openDropdown === 'employmentType' ? 'rotated' : ''}`}
                      />
                    </button>
                    {openDropdown === 'employmentType' && (
                      <div className="multi-select-menu">
                        {EMPLOYMENT_TYPES.map(type => (
                          <label key={type} className="multi-select-option">
                            <input
                              type="checkbox"
                              checked={preferences.employmentType.includes(type)}
                              onChange={() => togglePrefOption('employmentType', type)}
                            />
                            <span>{type}</span>
                          </label>
                        ))}
                      </div>
                    )}
                  </div>
                </div>
              </div>

              <div className="form-grid-2">
                <div className="form-group">
                  <label className="form-label">Salary Expectations (Optional — {country.currency})</label>
                  <div className="phone-input-group">
                    <span className="phone-code-prefix">{country.currencySymbol}</span>
                    <input
                      type="text"
                      className="form-input phone-number-input"
                      placeholder={country.salaryPlaceholder}
                      value={preferences.salaryExpectation}
                      onChange={(e) => updatePref('salaryExpectation', e.target.value)}
                    />
                  </div>
                </div>

                <div className="form-group">
                  <label className="form-label">When can you start?</label>
                  <select
                    className="form-input"
                    value={preferences.startAvailability}
                    onChange={(e) => updatePref('startAvailability', e.target.value)}
                  >
                    {START_AVAILABILITY.map(opt => (
                      <option key={opt} value={opt}>{opt}</option>
                    ))}
                  </select>
                </div>
              </div>

              {preferences.startAvailability === 'Select a date' && (
                <div className="form-group">
                  <label className="form-label">Select Start Date ({country.dateFormat})</label>
                  <div className="input-container">
                    <span className="input-icon-left"><Calendar size={16} /></span>
                    <input
                      type="text"
                      className="form-input has-icon-left"
                      placeholder={country.datePlaceholder}
                      value={preferences.startDate}
                      onChange={(e) => updatePref('startDate', e.target.value)}
                    />
                  </div>
                </div>
              )}
            </div>
          )}

          {/* ---------- STEP: CERTIFICATIONS & RESUME UPLOAD ---------- */}
          {viewMode === 'stepper' && currentStep.id === 'certifications' && (
            <div className="step-pane">
              <div className="step-intro">
                <h2>Certifications & Resume Upload</h2>
                <p>Add any certifications and upload your existing resume for reference before reviewing your profile.</p>
              </div>

              <div className="cert-section-block">
                <div className="item-header" style={{ borderBottom: 'none', marginBottom: '0.5rem' }}>
                  <h4>Certifications (Optional)</h4>
                  <button
                    type="button"
                    className="btn btn-outline btn-sm"
                    onClick={() => setCertifications(prev => [...prev, createEmptyCertification()])}
                  >
                    <Plus size={14} /> Add Certification
                  </button>
                </div>

                {certifications.length === 0 ? (
                  <p className="muted-hint">No certifications added yet. Click "Add Certification" if you have any.</p>
                ) : (
                  certifications.map((cert, idx) => (
                    <div key={idx} className="experience-card-item">
                      <div className="item-header">
                        <h4>Certification #{idx + 1}</h4>
                        <button
                          type="button"
                          className="btn-remove"
                          onClick={() => setCertifications(prev => prev.filter((_, i) => i !== idx))}
                        >
                          <Trash2 size={14} /> Remove
                        </button>
                      </div>
                      <div className="form-grid-2">
                        <div className="form-group">
                          <label className="form-label">Certification Name</label>
                          <input
                            type="text"
                            className="form-input"
                            placeholder="e.g. AWS Certified Cloud Practitioner"
                            value={cert.name}
                            onChange={(e) => updateCertification(idx, 'name', e.target.value)}
                          />
                        </div>
                        <div className="form-group">
                          <label className="form-label">Issuing Organisation</label>
                          <input
                            type="text"
                            className="form-input"
                            placeholder="e.g. Amazon Web Services"
                            value={cert.issuer}
                            onChange={(e) => updateCertification(idx, 'issuer', e.target.value)}
                          />
                        </div>
                      </div>
                      <div className="form-grid-2">
                        <div className="form-group">
                          <label className="form-label">Issue Date ({country.dateFormat})</label>
                          <input
                            type="text"
                            className="form-input"
                            placeholder={country.datePlaceholder}
                            value={cert.issueDate}
                            onChange={(e) => updateCertification(idx, 'issueDate', e.target.value)}
                          />
                        </div>
                        <div className="form-group">
                          <label className="form-label">Credential URL</label>
                          <input
                            type="url"
                            className="form-input"
                            placeholder="https://..."
                            value={cert.credentialUrl}
                            onChange={(e) => updateCertification(idx, 'credentialUrl', e.target.value)}
                          />
                        </div>
                      </div>
                    </div>
                  ))
                )}
              </div>

              <div className="resume-upload-box">
                <label className="form-label">Upload Existing Resume (PDF / DOCX)</label>
                <label className="upload-dropzone">
                  <input
                    type="file"
                    accept=".pdf,.doc,.docx"
                    onChange={handleResumeUpload}
                    hidden
                  />
                  <Upload size={26} className="upload-icon" />
                  {resumeFile ? (
                    <div className="uploaded-file-pill">
                      <FileText size={16} />
                      <span><strong>{resumeFile.name}</strong> ({resumeFile.sizeKb} KB)</span>
                    </div>
                  ) : (
                    <>
                      <strong>Click to upload your existing resume</strong>
                      <span>Supports PDF, DOC, DOCX</span>
                    </>
                  )}
                </label>
              </div>
            </div>
          )}

          {/* ==================== PREVIEW & REVIEW SECTION ==================== */}
          {viewMode === 'preview' && (
            <div className="step-pane preview-pane">
              <div className="step-intro">
                <h2>Review Your Profile</h2>
                <p>Verify all details below. Click <strong>Edit</strong> on any section to update it.</p>
              </div>

              {/* 1. Basic Info */}
              <div className="preview-section-card">
                <div className="preview-section-header">
                  <div className="section-title-wrap">
                    <User size={18} className="preview-section-icon" />
                    <h3>Basic Personal Information</h3>
                  </div>
                  <button type="button" className="btn-edit-section" onClick={() => handleEditFromPreview('basic')}>
                    <Pencil size={14} /> Edit
                  </button>
                </div>
                <div className="preview-grid">
                  <div className="preview-item">
                    <span className="p-label">Full Name</span>
                    <span className="p-value">{basicInfo.fullName || '—'}</span>
                  </div>
                  <div className="preview-item">
                    <span className="p-label">Document First / Last Name</span>
                    <span className="p-value">{[basicInfo.firstName, basicInfo.lastName].filter(Boolean).join(' ') || '—'}</span>
                  </div>
                  <div className="preview-item">
                    <span className="p-label">Email</span>
                    <span className="p-value">{basicInfo.email || '—'}</span>
                  </div>
                  <div className="preview-item">
                    <span className="p-label">Phone</span>
                    <span className="p-value">{basicInfo.phone ? `${country.phoneCode} ${basicInfo.phone}` : '—'}</span>
                  </div>
                  <div className="preview-item">
                    <span className="p-label">Country / DOB / Gender</span>
                    <span className="p-value">
                      {country.name} {basicInfo.dob ? `• ${basicInfo.dob}` : ''} {basicInfo.gender ? `• ${basicInfo.gender}` : ''}
                    </span>
                  </div>
                  <div className="preview-item">
                    <span className="p-label">Links</span>
                    <span className="p-value">
                      {[basicInfo.linkedinUrl && 'LinkedIn', basicInfo.githubUrl && 'GitHub', basicInfo.portfolioUrl && 'Portfolio']
                        .filter(Boolean)
                        .join(' • ') || '—'}
                    </span>
                  </div>
                </div>
              </div>

              {/* 2. US Address */}
              {countryCode === 'US' && (
                <div className="preview-section-card">
                  <div className="preview-section-header">
                    <div className="section-title-wrap">
                      <MapPin size={18} className="preview-section-icon" />
                      <h3>Current Address (US)</h3>
                    </div>
                    <button type="button" className="btn-edit-section" onClick={() => handleEditFromPreview('address')}>
                      <Pencil size={14} /> Edit
                    </button>
                  </div>
                  <div className="preview-item">
                    <span className="p-value">
                      {[address.street, address.city, address.state, address.zipCode, 'United States'].filter(Boolean).join(', ') || '—'}
                    </span>
                  </div>
                </div>
              )}

              {/* 3. Education */}
              <div className="preview-section-card">
                <div className="preview-section-header">
                  <div className="section-title-wrap">
                    <GraduationCap size={18} className="preview-section-icon" />
                    <h3>Education Details ({educations.length})</h3>
                  </div>
                  <button type="button" className="btn-edit-section" onClick={() => handleEditFromPreview('education')}>
                    <Pencil size={14} /> Edit
                  </button>
                </div>
                <div className="preview-list">
                  {educations.map((edu, idx) => (
                    <div key={idx} className="preview-list-item">
                      <div className="item-row-top">
                        <strong>{[edu.qualification, edu.specialization].filter(Boolean).join(' — ') || 'Qualification'}</strong>
                        <span className="item-duration">{edu.status}</span>
                      </div>
                      <div className="item-domain">
                        {edu.institution} {edu.universityBoard ? `(${edu.universityBoard})` : ''}
                      </div>
                      <div className="item-body">
                        {edu.startDate || '—'} → {edu.completionDate || '—'} {edu.cgpa ? `• CGPA/Score: ${edu.cgpa}` : ''}
                      </div>
                    </div>
                  ))}
                </div>
              </div>

              {/* 4. Experience */}
              <div className="preview-section-card">
                <div className="preview-section-header">
                  <div className="section-title-wrap">
                    <Briefcase size={18} className="preview-section-icon" />
                    <h3>Experience</h3>
                  </div>
                  <button type="button" className="btn-edit-section" onClick={() => handleEditFromPreview('experience')}>
                    <Pencil size={14} /> Edit
                  </button>
                </div>
                {experienceMode === 'none' ? (
                  <div className="preview-fresher-badge">No professional experience yet (Fresher)</div>
                ) : (
                  <div className="preview-list">
                    {experiences.map((exp, idx) => (
                      <div key={idx} className="preview-list-item">
                        <div className="item-row-top">
                          <strong>{exp.jobTitle || 'Role'}</strong> at <span>{exp.company || 'Company'}</span>
                          <span className="item-duration">
                            {exp.startDate || '—'} – {exp.currentlyWorking ? 'Present' : exp.endDate || '—'}
                          </span>
                        </div>
                        {exp.rolePurpose && <p className="item-body"><strong>Purpose:</strong> {exp.rolePurpose}</p>}
                        {exp.tasks.filter(Boolean).length > 0 && (
                          <p className="item-body"><strong>Tasks:</strong> {exp.tasks.filter(Boolean).join('; ')}</p>
                        )}
                        {exp.technologiesUsed && <div className="item-chips">{exp.technologiesUsed}</div>}
                      </div>
                    ))}
                  </div>
                )}
              </div>

              {/* 5. Projects */}
              <div className="preview-section-card">
                <div className="preview-section-header">
                  <div className="section-title-wrap">
                    <FolderGit2 size={18} className="preview-section-icon" />
                    <h3>Projects {hasProjects ? `(${projects.length})` : ''}</h3>
                  </div>
                  <button type="button" className="btn-edit-section" onClick={() => handleEditFromPreview('projects')}>
                    <Pencil size={14} /> Edit
                  </button>
                </div>
                {hasProjects !== true ? (
                  <div className="preview-fresher-badge">No projects added yet</div>
                ) : (
                  <div className="preview-list">
                    {projects.map((proj, idx) => (
                      <div key={idx} className="preview-list-item">
                        <div className="item-row-top">
                          <strong>{proj.title || `Project #${idx + 1}`}</strong>
                          <span className="item-duration">{proj.type}</span>
                        </div>
                        {proj.description && <p className="item-body">{proj.description}</p>}
                        <div className="item-chips">
                          {[proj.languages, proj.frameworks, proj.databases, proj.toolsLibraries].filter(Boolean).join(' • ')}
                        </div>
                      </div>
                    ))}
                  </div>
                )}
              </div>

              {/* 6. Skills */}
              <div className="preview-section-card">
                <div className="preview-section-header">
                  <div className="section-title-wrap">
                    <Wrench size={18} className="preview-section-icon" />
                    <h3>Categorized Skills ({skills.filter(s => s.name.trim()).length})</h3>
                  </div>
                  <button type="button" className="btn-edit-section" onClick={() => handleEditFromPreview('skills')}>
                    <Pencil size={14} /> Edit
                  </button>
                </div>
                <div className="preview-skills-wrap">
                  {skills.filter(s => s.name.trim()).map((sk, idx) => (
                    <span key={idx} className="preview-skill-tag">
                      <strong>{sk.name}</strong> • {sk.proficiency} ({sk.whereUsed})
                    </span>
                  ))}
                </div>
              </div>

              {/* 7. Work Auth (US Only) */}
              {countryCode === 'US' && (
                <div className="preview-section-card">
                  <div className="preview-section-header">
                    <div className="section-title-wrap">
                      <ShieldCheck size={18} className="preview-section-icon" />
                      <h3>Work Authorization (US)</h3>
                    </div>
                    <button type="button" className="btn-edit-section" onClick={() => handleEditFromPreview('workAuth')}>
                      <Pencil size={14} /> Edit
                    </button>
                  </div>
                  <div className="preview-grid">
                    <div className="preview-item">
                      <span className="p-label">Visa Status</span>
                      <span className="p-value">{workAuth.visaStatus || '—'}</span>
                    </div>
                    <div className="preview-item">
                      <span className="p-label">Authorized to Work</span>
                      <span className="p-value">{workAuth.authorizedToWork || '—'}</span>
                    </div>
                  </div>
                </div>
              )}

              {/* 8. Preferences & Certs */}
              <div className="preview-section-card">
                <div className="preview-section-header">
                  <div className="section-title-wrap">
                    <Compass size={18} className="preview-section-icon" />
                    <h3>Work Preferences, Certifications & Resume</h3>
                  </div>
                  <button type="button" className="btn-edit-section" onClick={() => handleEditFromPreview('preferences')}>
                    <Pencil size={14} /> Edit
                  </button>
                </div>
                <div className="preview-grid">
                  <div className="preview-item">
                    <span className="p-label">Target Roles</span>
                    <span className="p-value">{preferences.targetRoles || '—'}</span>
                  </div>
                  <div className="preview-item">
                    <span className="p-label">Locations</span>
                    <span className="p-value">{preferences.preferredLocations.join(', ') || '—'}</span>
                  </div>
                  <div className="preview-item">
                    <span className="p-label">Arrangement / Type</span>
                    <span className="p-value">
                      {preferences.workArrangement.join(', ') || '—'} • {preferences.employmentType.join(', ') || '—'}
                    </span>
                  </div>
                  <div className="preview-item">
                    <span className="p-label">Availability / Salary</span>
                    <span className="p-value">
                      {preferences.startAvailability === 'Select a date' ? preferences.startDate : preferences.startAvailability}
                      {preferences.salaryExpectation ? ` • ${country.currencySymbol}${preferences.salaryExpectation}` : ''}
                    </span>
                  </div>
                  <div className="preview-item">
                    <span className="p-label">Resume Uploaded</span>
                    <span className="p-value">{resumeFile ? resumeFile.name : 'Not uploaded'}</span>
                  </div>
                  <div className="preview-item">
                    <span className="p-label">Certifications</span>
                    <span className="p-value">{certifications.length} added</span>
                  </div>
                </div>
              </div>

              {/* Specialist Help Decision */}
              <div className="specialist-cta-card">
                <h3>Do you need any help with a specialist?</h3>
                <p>Get 1-on-1 profile review guidance from a UniqueRole specialist on Topmate, or proceed directly to our subscription plans.</p>
                <div className="specialist-choice-row">
                  <button
                    type="button"
                    className={`btn btn-outline ${needsSpecialist === true ? 'active-choice' : ''}`}
                    onClick={() => {
                      setNeedsSpecialist(true)
                      setViewMode('specialist')
                    }}
                  >
                    <Headphones size={16} /> Yes, Connect with a Specialist (Topmate)
                  </button>
                  <button
                    type="button"
                    className="btn btn-primary"
                    onClick={() => {
                      setNeedsSpecialist(false)
                      setViewMode('plans')
                    }}
                  >
                    <CreditCard size={16} /> No, View Subscription Plans
                  </button>
                </div>
              </div>
            </div>
          )}

          {/* ==================== SPECIALIST TOPMATE BOOKING ==================== */}
          {viewMode === 'specialist' && (
            <div className="step-pane success-pane">
              <div className="success-icon-badge" style={{ backgroundColor: 'var(--color-primary-light)', color: 'var(--color-primary)' }}>
                <Headphones size={42} />
              </div>
              <h2>Book Your 1-on-1 Profile Review</h2>
              <p className="success-desc">
                Connect directly with a UniqueRole career specialist on Topmate to review your profile, projects, and resume readiness.
              </p>

              <div className="topmate-card">
                <h4>UniqueRole Profile Specialist</h4>
                <p>30-min Live Profile Audit • Project & Resume Framing • Role Strategy</p>
                <a
                  href="https://topmate.io/"
                  target="_blank"
                  rel="noreferrer"
                  className="btn btn-primary"
                >
                  Book Slot on Topmate <ExternalLink size={16} />
                </a>
              </div>

              <div className="preview-action-row" style={{ marginTop: '1.5rem' }}>
                <button type="button" className="btn btn-outline" onClick={() => setViewMode('preview')}>
                  <ChevronLeft size={16} /> Back to Review
                </button>
                <button type="button" className="btn btn-secondary" onClick={() => setViewMode('plans')}>
                  View Subscription Plans <ArrowRight size={16} />
                </button>
              </div>
            </div>
          )}

          {/* ==================== SUBSCRIPTION PLANS ==================== */}
          {viewMode === 'plans' && (
            <div className="step-pane">
              <div className="step-intro" style={{ textAlign: 'center' }}>
                <h2>Choose Your UniqueRole Plan</h2>
                <p>Select a plan to activate verified opportunity matching and custom resume preparation.</p>
              </div>

              <div className="plans-grid">
                <div className={`plan-card ${selectedPlan === 'starter' ? 'selected' : ''}`} onClick={() => setSelectedPlan('starter')}>
                  <h3>Starter</h3>
                  <div className="plan-price">{countryCode === 'IN' ? '₹0' : '$0'}<span>/month</span></div>
                  <ul>
                    <li>Central UniqueRole Profile</li>
                    <li>Curated verified opportunities</li>
                    <li>Basic application tracker</li>
                  </ul>
                </div>

                <div className={`plan-card popular ${selectedPlan === 'pro' ? 'selected' : ''}`} onClick={() => setSelectedPlan('pro')}>
                  <span className="plan-badge">Recommended</span>
                  <h3>Pro Career</h3>
                  <div className="plan-price">{countryCode === 'IN' ? '₹499' : '$19'}<span>/month</span></div>
                  <ul>
                    <li>Everything in Starter</li>
                    <li>Job-specific tailored resumes</li>
                    <li>Priority eligibility matching</li>
                  </ul>
                </div>

                <div className={`plan-card ${selectedPlan === 'elite' ? 'selected' : ''}`} onClick={() => setSelectedPlan('elite')}>
                  <h3>Elite Mentorship</h3>
                  <div className="plan-price">{countryCode === 'IN' ? '₹1,499' : '$49'}<span>/month</span></div>
                  <ul>
                    <li>Everything in Pro Career</li>
                    <li>1-on-1 Topmate specialist reviews</li>
                    <li>LinkedIn & portfolio optimization</li>
                  </ul>
                </div>
              </div>

              <div className="preview-action-row" style={{ marginTop: '2rem' }}>
                <button type="button" className="btn btn-outline" onClick={() => setViewMode('preview')}>
                  <ChevronLeft size={16} /> Back to Review
                </button>
                <button type="button" className="btn btn-primary" onClick={() => setViewMode('done')}>
                  Complete Registration <Sparkles size={16} />
                </button>
              </div>
            </div>
          )}

          {/* ==================== FINAL COMPLETION ==================== */}
          {viewMode === 'done' && (
            <div className="step-pane success-pane">
              <div className="success-icon-badge">
                <CheckCircle2 size={48} />
              </div>
              <h2>Registration Complete!</h2>
              <p className="success-desc">
                Welcome to UniqueRole, <strong>{basicInfo.fullName}</strong>. Your profile ({country.name}) is saved and ready.
              </p>
              <button
                type="button"
                className="btn btn-primary"
                style={{ marginTop: '1rem' }}
                onClick={onNavigateToLogin}
              >
                Proceed to Log In <ArrowRight size={16} />
              </button>
            </div>
          )}

        </div>

        {/* Stepper Footer Controls */}
        {viewMode === 'stepper' && (
          <div className="stepper-footer">
            <button type="button" className="btn btn-outline" onClick={handleBack}>
              <ChevronLeft size={16} /> {stepIndex === 0 ? 'Change Country' : 'Back'}
            </button>

            {isEditingFromPreview ? (
              <button type="button" className="btn btn-primary" onClick={handleSaveAndReturnPreview}>
                Save & Return to Preview <CheckCircle2 size={16} />
              </button>
            ) : (
              <button type="button" className="btn btn-primary" onClick={handleNext}>
                {stepIndex < activeSteps.length - 1 ? (
                  <>Next Step <ChevronRight size={16} /></>
                ) : (
                  <>Review Full Profile <ArrowRight size={16} /></>
                )}
              </button>
            )}
          </div>
        )}
      </div>
    </div>
  )
}
